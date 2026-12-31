package com.yatmk.test.adapter.input.rest.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.domain.presentation.ApiDownloadInput;
import com.yatmk.test.ports.domain.presentation.ApiPartialInput;

public interface AbstractResponseController {
	public default <T> ResponseEntity<ApiDataResponse<T>> ok(T data) {
		HttpStatus status = HttpStatus.OK;
		return ResponseEntity.status(status).body(ApiDataResponse.<T>builder().data(data)
				.httpStatus(status.value()).status(status.toString()).build());
	}

	public default <T> ResponseEntity<ApiDataResponse<T>> create(T data) {
		HttpStatus status = HttpStatus.CREATED;
		return ResponseEntity.status(status).body(ApiDataResponse.<T>builder().data(data)
				.httpStatus(status.value()).status(status.toString()).build());
	}

	public default ResponseEntity<Void> noContent() {

		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	public default <T> ResponseEntity<ApiDataResponse<T>> async(T data) {

		HttpStatus status = HttpStatus.ACCEPTED;
		return ResponseEntity.status(status)
				.body(ApiDataResponse.<T>builder()
						.data(data)
						.httpStatus(status.value())
						.status(status.toString())
						.build());
	}

	public default ResponseEntity<byte[]> download(ApiDownloadInput apiDownloadInput) {
		return ResponseEntity.status(HttpStatus.OK).header("Content-Type", "application/octet-stream")
				.header("Content-Disposition", "attachment; filename=" + apiDownloadInput.getValidName())
				.header("Content-Length", String.valueOf(apiDownloadInput.getBytes().length))
				.body(apiDownloadInput.getBytes());
	}

	public default ResponseEntity<byte[]> partial(ApiPartialInput apiPartialInput) {
		return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
				.header("Content-Type", apiPartialInput.getContent() + "/" + apiPartialInput.getExt())
				.header("Accept-Ranges", "bytes").header("Content-Length", String.valueOf(apiPartialInput.getLenght()))
				.header("Content-Range", "bytes" + " " + apiPartialInput.getStart() + "-" + apiPartialInput.getEnd()
						+ "/" + apiPartialInput.getSize())
				.body(apiPartialInput.getBytes());
	}

}
