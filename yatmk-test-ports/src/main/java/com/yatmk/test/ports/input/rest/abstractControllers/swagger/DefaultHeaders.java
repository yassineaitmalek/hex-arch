package com.yatmk.test.ports.input.rest.abstractControllers.swagger;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE, ElementType.METHOD })
@Parameters({
                @Parameter(name = "X-Correlation-Id", description = "Correlation ID", required = true, example = "<UUID>", in = ParameterIn.HEADER),
                @Parameter(name = "originalApp", description = "Original App", required = true, example = "originalApp", in = ParameterIn.HEADER),
})
public @interface DefaultHeaders {
}
