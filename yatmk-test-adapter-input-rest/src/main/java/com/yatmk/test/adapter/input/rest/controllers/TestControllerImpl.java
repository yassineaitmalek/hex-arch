package com.yatmk.test.adapter.input.rest.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.domain.test.TestCreation;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.domain.test.TestUpdate;
import com.yatmk.test.ports.infrastructure.TestBusinessService;
import com.yatmk.test.ports.input.rest.TestController;

import lombok.RequiredArgsConstructor;

// @Hidden
@Validated
@RestController
@RequiredArgsConstructor
public class TestControllerImpl implements TestController, AbstractResponseController {

	private final TestBusinessService testBusinessService;

	@Override
	public ResponseEntity<ApiDataResponse<TestDTO>> createTest(TestCreation creation) {
		return create(() -> testBusinessService.create(creation));
	}

	@Override
	public ResponseEntity<ApiDataResponse<List<TestDTO>>> getAudit(Long id) {
		return ok(() -> testBusinessService.getAudit(id));
	}

	@Override
	public ResponseEntity<ApiDataResponse<TestDTO>> get(Long id) {
		return ok(() -> testBusinessService.get(id));
	}

	@Override
	public ResponseEntity<Void> delete(Long id) {
		return noContent(() -> testBusinessService.delete(id));
	}

	@Override
	public ResponseEntity<ApiDataResponse<TestDTO>> update(Long id, TestUpdate update) {
		return ok(() -> testBusinessService.update(id, update));
	}

}
