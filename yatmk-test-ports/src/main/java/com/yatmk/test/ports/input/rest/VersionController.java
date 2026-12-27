package com.yatmk.test.ports.input.rest;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yatmk.test.ports.domain.dto.VersionDTO;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractRequestController;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractResponseController;
import com.yatmk.test.ports.input.rest.abstractControllers.DefaultHeaders;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "version")
@DefaultHeaders
@RequestMapping(VersionController.PATH)
public interface VersionController extends AbstractResponseController, AbstractRequestController {

	public static final String PATH = "/api/version";

	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<VersionDTO>> getVersion();

}
