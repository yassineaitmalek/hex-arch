package com.yatmk.test.server.config;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class MailAuthenticator extends Authenticator {

	@Value("${spring.mail.username}")
	private final String userName;

	@Value("${spring.mail.password}")
	private final String password;

	@Override
	protected PasswordAuthentication getPasswordAuthentication() {
		return new PasswordAuthentication(userName, password);
	}

}
