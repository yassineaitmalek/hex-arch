package com.yatmk.test.adapter.input.rest.controllers;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.common.qrcode.QrCodeDecoder;
import com.yatmk.test.common.qrcode.QrCodeEncoder;
import com.yatmk.test.ports.domain.dto.FileInput;
import com.yatmk.test.ports.domain.dto.QrInput;
import com.yatmk.test.ports.domain.exception.ServerSideException;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.domain.presentation.ApiDownloadInput;
import com.yatmk.test.ports.input.rest.QrCodeController;

import java.io.InputStream;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Validated
@RestController
@RequiredArgsConstructor
public class QrCodeControllerImpl implements QrCodeController, AbstractResponseController {

	private final QrCodeEncoder qrCodeEncoder;

	private final QrCodeDecoder qrCodeDecoder;

	public ResponseEntity<ApiDataResponse<String>> decode(FileInput input) {

		Objects.requireNonNull(input);
		Objects.requireNonNull(input.getFile(), "file must not be null");
		MultipartFile file = input.getFile();
		try (InputStream stream = file.getInputStream()) {
			String decodedText = qrCodeDecoder.decode(stream);
			return ok(decodedText);
		} catch (Exception e) {
			throw new ServerSideException("Failed to decode QR Code", e);
		}
	}

	public ResponseEntity<byte[]> encode(QrInput input) {
		Objects.requireNonNull(input);
		Objects.requireNonNull(input.getText(), "Text must not be null");
		byte[] qrCodeBytes = qrCodeEncoder.encode(input.getText(), input.getHeight(), input.getWidth());
		ApiDownloadInput apiDownloadInput = ApiDownloadInput.builder().fileName("qr_code_" + UUID.randomUUID())
				.bytes(qrCodeBytes).ext("png").build();
		return download(apiDownloadInput);
	}

}
