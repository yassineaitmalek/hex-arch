package com.yatmk.test.ports.input.rest.abstractControllers.swagger;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.http.MediaType;

import com.yatmk.test.ports.domain.dto.FileInput;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
@RequestBody(required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(implementation = FileInput.class)))
public @interface ContainMultiPart {

}
