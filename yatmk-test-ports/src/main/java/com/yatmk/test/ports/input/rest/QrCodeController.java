package com.yatmk.test.ports.input.rest;

import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yatmk.test.ports.domain.dto.FileInput;
import com.yatmk.test.ports.domain.dto.QrInput;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractResponseController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping(QrCodeController.PATH)
@Tag(name = "qr-code", description = "Operations for QR Code")
public interface QrCodeController extends AbstractResponseController {

	public static final String PATH = "/api/qr-code";

	@Operation(summary = "Decode a QR Code")
	@io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(implementation = FileInput.class)))
	@ApiResponse(responseCode = "200", description = "QR Code decoded successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@PutMapping(value = "/decode", consumes = {
			MediaType.MULTIPART_FORM_DATA_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<String>> decode(@ParameterObject @ModelAttribute FileInput input);

	@ApiResponse(responseCode = "200", description = "OK", content = @Content(mediaType = "application/octet-stream", schema = @Schema(type = "string", format = "binary")))
	@PostMapping(value = "/encode", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
	public ResponseEntity<byte[]> encode(@ParameterObject @ModelAttribute QrInput input);

}
