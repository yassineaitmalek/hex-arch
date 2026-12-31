package com.yatmk.test.ports.input.rest;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.domain.test.TestCreation;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.domain.test.TestUpdate;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractRequestController;
import com.yatmk.test.ports.input.rest.abstractControllers.AbstractResponseController;
import com.yatmk.test.ports.input.rest.abstractControllers.swagger.CommonErrors;
import com.yatmk.test.ports.input.rest.abstractControllers.swagger.DefaultHeaders;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

// @Hidden
@DefaultHeaders
@RequestMapping(TestController.PATH)
@Tag(name = "test", description = "Operations for Test")
public interface TestController extends AbstractResponseController, AbstractRequestController {

	public static final String PATH = "/api/test";

	public static final String PATH_FRAGMENT = "/{id}";

	@Operation(summary = "Create a new test")
	@CommonErrors
	@ApiResponse(responseCode = "201", description = "Test created successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<TestDTO>> createTest(@RequestBody TestCreation creation);

	@Operation(summary = "Get test audit by ID")
	@CommonErrors
	@ApiResponse(responseCode = "200", description = "Test audit retrieved successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@GetMapping(value = PATH_FRAGMENT + "/audit", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<List<TestDTO>>> getAudit(@PathVariable Long id);

	@Operation(summary = "Get test by ID")
	@CommonErrors
	@ApiResponse(responseCode = "200", description = "Test retrieved successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@GetMapping(value = PATH_FRAGMENT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<TestDTO>> get(@PathVariable Long id);

	@Operation(summary = "Delete test by ID")
	@CommonErrors
	@ApiResponse(responseCode = "204", description = "Test deleted successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@DeleteMapping(value = PATH_FRAGMENT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> delete(@PathVariable Long id);

	@Operation(summary = "Update test by ID")
	@CommonErrors
	@ApiResponse(responseCode = "200", description = "Test updated successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
	@PatchMapping(value = PATH_FRAGMENT, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiDataResponse<TestDTO>> update(@PathVariable Long id, @RequestBody TestUpdate update);

}
