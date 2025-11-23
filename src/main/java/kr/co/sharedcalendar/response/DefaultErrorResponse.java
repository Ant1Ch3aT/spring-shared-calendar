package kr.co.sharedcalendar.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record DefaultErrorResponse(
        @Schema(example = "200") int code,
        String message
) implements IErrorResponse {
}