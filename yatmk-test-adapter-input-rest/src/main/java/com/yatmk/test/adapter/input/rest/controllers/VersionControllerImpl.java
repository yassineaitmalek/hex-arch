package com.yatmk.test.adapter.input.rest.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.adapter.input.rest.config.properties.AppRestVersionProperies;
import com.yatmk.test.ports.domain.dto.VersionDTO;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.input.rest.VersionController;

import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequiredArgsConstructor
public class VersionControllerImpl implements VersionController, AbstractResponseController {

	private final AppRestVersionProperies appRestVersionProperies;

	@Override
	public ResponseEntity<ApiDataResponse<VersionDTO>> getVersion() {
		return ok(() -> VersionDTO.builder().version(appRestVersionProperies.getVersion()).build());
	}

}
