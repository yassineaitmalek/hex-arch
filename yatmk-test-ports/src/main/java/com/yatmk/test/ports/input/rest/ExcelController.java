package com.yatmk.test.ports.input.rest;

import java.util.List;

import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yatmk.test.ports.domain.dto.FileInput;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractResponseController;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping(ExcelController.PATH)
@Tag(name = "excel-io", description = "Excel Input/Output")
public interface ExcelController extends AbstractResponseController {

	public static final String PATH = "/api/excel-io";

	@ApiResponse(responseCode = "200", description = "OK", content = @Content(mediaType = "application/octet-stream", schema = @Schema(type = "string", format = "binary")))
	@GetMapping(value = "/download", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
	public ResponseEntity<byte[]> downloadSimpleXLSX();

	@io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(implementation = FileInput.class)))
	@ApiResponse(responseCode = "200", description = "excel file imported successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@PutMapping(value = "/import", consumes = {
			MediaType.MULTIPART_FORM_DATA_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<Object>> importSimpleXLSX(
			@ParameterObject @ModelAttribute FileInput fileDTO);

}
