package com.yatmk.test.adapter.input.rest.controllers;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.adapter.input.rest.mappers.MailMapper;
import com.yatmk.test.ports.domain.dto.MailInput;
import com.yatmk.test.ports.domain.events.Mail;
import com.yatmk.test.ports.domain.events.SchedulerParams;
import com.yatmk.test.ports.events.LocalScheduler;
import com.yatmk.test.ports.events.SendMailEvent;
import com.yatmk.test.ports.input.rest.MailController;

import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequiredArgsConstructor
public class MailControllerImpl implements MailController, AbstractResponseController {

	private final SendMailEvent sendMailEvent;

	private final LocalScheduler localScheduler;

	private final MailMapper mailMapper;

	@Override
	public ResponseEntity<Void> sendMail(MailInput mailInput) {
		Mail mail = mailMapper.toDomain(mailInput);
		return noContent(() -> sendMailEvent.send(mail));
	}

	@Override
	public ResponseEntity<Void> sendMailScheduled(MailInput mailInput) {
		Mail mail = mailMapper.toDomain(mailInput);

		LocalDateTime starTime = LocalDateTime.now().plusSeconds(50);

		SchedulerParams<Mail> schedulerParams = SchedulerParams.<Mail>builder().object(mail).jobName("mailJob")
				.mapKey("mail").jobId(UUID.randomUUID().toString()).group("MAIL_GROUP").description("scheduel mail")
				.startAt(ZonedDateTime.of(starTime, ZoneId.of("Africa/Casablanca"))).reccurent(Boolean.FALSE).build();

		return noContent(() -> localScheduler.schedule(schedulerParams));
	}

}
