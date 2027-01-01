package com.yatmk.test.adapter.input.rest.config;

import com.yatmk.test.ports.domain.presentation.ApiDownloadInput;
import com.yatmk.test.ports.domain.presentation.ApiPartialInput;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public interface AbstractResponseController {
	public default <T> ResponseEntity<T> ok(T data) {

		return ResponseEntity.status(HttpStatus.OK).body(data);
	}

	public default <T> ResponseEntity<T> create(T data) {

		return ResponseEntity.status(HttpStatus.CREATED).body(data);
	}

	public default ResponseEntity<Void> noContent() {

		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	public default <T> ResponseEntity<T> async(T data) {
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(data);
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
