package com.yatmk.test.adapter.events.services;

import com.yatmk.test.adapter.events.events.MailEvent;
import com.yatmk.test.adapter.events.events.MailEvent.MailFile;
import com.yatmk.test.ports.domain.exception.ServerSideException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.Message.RecipientType;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailService {

	@Value("${spring.mail.username}")
	private final String from;

	private final Session session;

	private final JavaMailSender mailSender;

	public static final long EMAIL_LIMIT_SIZE = 20l * 1024 * 1024;

	public void send(MailEvent mailEvent) {
		validateMail(mailEvent);
		try {
			MimeMessage message = new MimeMessage(session);
			Multipart multipart = new MimeMultipart();

			// add From
			message.setFrom(new InternetAddress(from));

			// add To and CC
			for (String dest : mailEvent.getTo()) {
				message.addRecipient(RecipientType.TO, new InternetAddress(dest));
			}

			for (String dest : mailEvent.getCopy()) {
				message.addRecipient(RecipientType.CC, new InternetAddress(dest));
			}

			// add Subject
			message.setSubject(mailEvent.getSubject());

			// add the text part
			MimeBodyPart textBodyPart = new MimeBodyPart();
			String text = Objects.isNull(mailEvent.getBody()) ? "" : mailEvent.getBody();
			textBodyPart.setContent(text, "text/html; charset=utf-8");
			multipart.addBodyPart(textBodyPart);

			// add the attachments part
			List<MailFile> attachments = Objects.isNull(mailEvent.getAttachments())
					? Collections.emptyList()
					: mailEvent.getAttachments();
			for (MailFile mailFile : attachments) {
				if (Objects.isNull(mailFile)) {
					continue;
				}
				try (InputStream inputStream = mailFile.getInputStream()) {
					if (Objects.isNull(inputStream)) {
						continue;
					}
					String contentType = mailFile.getContentType() != null
							? mailFile.getContentType()
							: "application/octet-stream";

					MimeBodyPart attachmentBodyPart = new MimeBodyPart();
					DataSource dataSource = new ByteArrayDataSource(inputStream, contentType);
					attachmentBodyPart.setDataHandler(new DataHandler(dataSource));
					attachmentBodyPart.setFileName(mailFile.getFileName());
					attachmentBodyPart.setDisposition(Part.ATTACHMENT);
					multipart.addBodyPart(attachmentBodyPart);
				}
			}

			message.setContent(multipart);

			// send Message
			mailSender.send(message);
		} catch (Exception e) {
			throw new ServerSideException(e);
		}
	}

	private void validateMail(MailEvent mailEvent) {
		if (Objects.isNull(mailEvent)) {
			throw new ServerSideException("MailEvent cannot be null");
		}
		int toSize = mailEvent.getTo().size();
		if (toSize == 0) {
			throw new ServerSideException("MailEvent must have at least one recipient");
		}
		long totalSize = mailEvent.getAttachmentsSize();
		if (totalSize >= EMAIL_LIMIT_SIZE) {
			throw new ServerSideException("The total attachment size exceeds the limit");
		}
	}

}
