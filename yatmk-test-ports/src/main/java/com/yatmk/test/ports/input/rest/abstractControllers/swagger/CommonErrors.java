package com.yatmk.test.ports.input.rest.abstractControllers.swagger;


import com.yatmk.test.ports.domain.presentation.ApiExceptionResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Retention( RetentionPolicy.RUNTIME )
@Target( {ElementType.METHOD} )
@ApiResponse( responseCode = "400", description = "Bad Request", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
@ApiResponse( responseCode = "401", description = "Unauthorized", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
@ApiResponse( responseCode = "403", description = "Forbidden", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
@ApiResponse( responseCode = "404", description = "Not Found", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
@ApiResponse( responseCode = "422", description = "Unprocessable Entity", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
@ApiResponse( responseCode = "429", description = "Too Many Requests", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
@ApiResponse( responseCode = "500", description = "Internal Server Error", content = @Content( mediaType = "application/json", schema = @Schema( implementation = ApiExceptionResponse.class ) ) )
public @interface CommonErrors {

}
