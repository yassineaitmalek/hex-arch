package com.yatmk.test.adapter.input.rest.config;

import com.yatmk.test.ports.domain.presentation.ApiExceptionResponse;
import com.yatmk.test.ports.input.rest.abstractControllers.swagger.DefaultHeaders;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.WebRequest;

public interface AbstractErrorController {

	public default String getCorrelationId(WebRequest request) {
		String correlationId = request.getHeader(DefaultHeaders.REQUEST_ID_HEADER);
		if (Objects.isNull(correlationId)) {
			correlationId = (String) request.getAttribute(DefaultHeaders.REQUEST_ID_HEADER,
					RequestAttributes.SCOPE_REQUEST);
		}
		return correlationId;
	}

	public default ResponseEntity<ApiExceptionResponse> internalException(Exception exception, WebRequest request) {
		HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
		return ResponseEntity.status(status)
				.body(ApiExceptionResponse.builder().id(getCorrelationId(request)).message(exception.getMessage())
						.httpStatus(status.value()).status(status.toString()).path(request.getDescription(false))
						.build());
	}

	public default ResponseEntity<ApiExceptionResponse> badRequest(Exception exception, WebRequest request) {
		HttpStatus status = HttpStatus.BAD_REQUEST;
		return ResponseEntity.status(status)
				.body(ApiExceptionResponse.builder().id(getCorrelationId(request)).message(exception.getMessage())
						.httpStatus(status.value()).status(status.toString()).path(request.getDescription(false))
						.build());
	}

	public default ResponseEntity<ApiExceptionResponse> notFound(Exception exception, WebRequest request) {
		HttpStatus status = HttpStatus.NOT_FOUND;
		return ResponseEntity.status(status)
				.body(ApiExceptionResponse.builder().id(getCorrelationId(request)).message(exception.getMessage())
						.httpStatus(status.value()).status(status.toString()).path(request.getDescription(false))
						.build());
	}

	public default ResponseEntity<ApiExceptionResponse> tooManyRequests(Exception exception, WebRequest request) {
		HttpStatus status = HttpStatus.TOO_MANY_REQUESTS;
		return ResponseEntity.status(status)
				.body(ApiExceptionResponse.builder().id(getCorrelationId(request)).message(exception.getMessage())
						.httpStatus(status.value()).status(status.toString()).path(request.getDescription(false))
						.build());
	}

}
