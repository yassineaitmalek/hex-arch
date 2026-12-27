package com.yatmk.test.adapter.events.events;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Setter
@Getter
public class MailEvent extends ApplicationEvent {

	private List<String> to;

	private List<String> copy;

	private String subject;

	private String body;

	private List<MailFile> attachments;

	/**
	 * @param to
	 * @param copy
	 * @param subject
	 * @param body
	 * @param files
	 */
	public MailEvent(
			Object source, List<String> to, List<String> copy, String subject, String body,
			List<MailFile> attachments) {
		super(source);
		this.to = to;
		this.copy = copy;
		this.subject = subject;
		this.body = body;
		this.attachments = attachments;
	}

	@Setter
	@Getter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class MailFile {

		private InputStream inputStream;

		private String contentType;

		private String fileName;

		private Long fileSize;
		// case multipartFile : new ByteArrayDataSource(file.getBytes(),
		// file.getContentType());
		// case local file : new FileDataSource(file);

	}

	public List<String> getTo() {
		if (Objects.isNull(to)) {
			return Collections.emptyList();
		}
		return to.stream()
				.filter(Objects::nonNull)
				.filter(s -> !s.isEmpty())
				.distinct().collect(Collectors.toList());
	}

	public List<String> getCopy() {
		if (Objects.isNull(copy)) {
			return Collections.emptyList();
		}
		return copy.stream()
				.filter(Objects::nonNull)
				.filter(s -> !s.isEmpty())
				.distinct().collect(Collectors.toList());
	}

	public long getAttachmentsSize() {
		return Optional.ofNullable(attachments)
				.orElseGet(Collections::emptyList)
				.stream()
				.filter(Objects::nonNull)
				.map(e -> e.getFileSize())
				.filter(Objects::nonNull)
				.reduce(0l, (a, b) -> a + b);
	}

}
