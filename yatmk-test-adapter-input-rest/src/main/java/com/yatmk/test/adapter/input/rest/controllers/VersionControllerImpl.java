package com.yatmk.test.adapter.input.rest.controllers;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.adapter.input.rest.config.properties.AppRestVersionProperies;
import com.yatmk.test.ports.domain.dto.VersionDTO;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.input.rest.VersionController;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequiredArgsConstructor
public class VersionControllerImpl implements VersionController, AbstractResponseController {

	private final AppRestVersionProperies appRestVersionProperies;

	@Override
	public ResponseEntity<ApiDataResponse<VersionDTO>> getVersion() {
		VersionDTO versionDTO = VersionDTO.builder().version(appRestVersionProperies.getVersion()).build();
		return ok(versionDTO);
	}

}
