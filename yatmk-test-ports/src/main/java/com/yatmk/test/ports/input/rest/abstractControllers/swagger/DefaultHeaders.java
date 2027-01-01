package com.yatmk.test.ports.input.rest.abstractControllers.swagger;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@Parameters({
		@Parameter(name = DefaultHeaders.REQUEST_ID_HEADER, description = "Correlation ID", required = true, example = "<UUID>", in = ParameterIn.HEADER),
		@Parameter(name = DefaultHeaders.ORIGINAL_APP_HEADER, description = "Original App", required = true, example = "originalApp", in = ParameterIn.HEADER),})
public @interface DefaultHeaders {

	public static final String REQUEST_ID_HEADER = "X-Correlation-Id";
	public static final String ORIGINAL_APP_HEADER = "X-Original-App";
}
