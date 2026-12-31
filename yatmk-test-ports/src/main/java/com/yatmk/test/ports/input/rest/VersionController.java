package com.yatmk.test.ports.input.rest;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yatmk.test.ports.domain.dto.VersionDTO;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractRequestController;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractResponseController;
import com.yatmk.test.ports.input.rest.abstractControllers.swagger.CommonErrors;
import com.yatmk.test.ports.input.rest.abstractControllers.swagger.DefaultHeaders;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "version")
@DefaultHeaders
@RequestMapping(VersionController.PATH)
public interface VersionController extends AbstractResponseController, AbstractRequestController {

	public static final String PATH = "/api/version";

	@Operation(summary = "Get the current version of the application")
	@CommonErrors
	@ApiResponse(responseCode = "200", description = "Version retrieved successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<VersionDTO>> getVersion();

}
