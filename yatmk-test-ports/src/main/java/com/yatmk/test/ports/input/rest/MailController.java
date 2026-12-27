package com.yatmk.test.ports.input.rest;

import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yatmk.test.ports.domain.dto.MailInput;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractResponseController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping(MailController.PATH)
@Tag(name = "mail", description = "Operations for Mail")
public interface MailController extends AbstractResponseController {

	public static final String PATH = "/api/mail";

	public static final String PATH_FRAGMENT = "/{id}";

	@Operation(summary = "Create a new mail")
	@io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(implementation = MailInput.class)))
	@ApiResponse(responseCode = "200", description = "Mail sent successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@PutMapping(consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> sendMail(@ParameterObject @ModelAttribute MailInput mailInput);

	@Operation(summary = "Create a new mail Scheduled")
	@io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(implementation = MailInput.class)))
	@ApiResponse(responseCode = "200", description = "Mail sent successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@PutMapping(value = "/scheduled", consumes = {
			MediaType.MULTIPART_FORM_DATA_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> sendMailScheduled(@ParameterObject @ModelAttribute MailInput mailInput);
}
