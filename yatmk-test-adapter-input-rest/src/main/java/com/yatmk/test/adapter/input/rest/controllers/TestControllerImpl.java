package com.yatmk.test.adapter.input.rest.controllers;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.ports.domain.test.TestCreation;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.domain.test.TestUpdate;
import com.yatmk.test.ports.infrastructure.TestBusinessService;
import com.yatmk.test.ports.input.rest.TestController;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

// @Hidden
@Validated
@RestController
@RequiredArgsConstructor
public class TestControllerImpl implements TestController, AbstractResponseController {

	private final TestBusinessService testBusinessService;

	@Override
	public ResponseEntity<TestDTO> createTest(TestCreation creation) {

		return create(testBusinessService.create(creation));
	}

	@Override
	public ResponseEntity<List<TestDTO>> getAudit(Long id) {
		return ok(testBusinessService.getAudit(id));
	}

	@Override
	public ResponseEntity<TestDTO> get(Long id) {
		return ok(testBusinessService.get(id));
	}

	@Override
	public ResponseEntity<Void> delete(Long id) {
		testBusinessService.delete(id);
		return noContent();
	}

	@Override
	public ResponseEntity<TestDTO> update(Long id, TestUpdate update) {
		return ok(testBusinessService.update(id, update));
	}

}
