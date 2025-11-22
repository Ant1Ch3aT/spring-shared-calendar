package kr.co.sharedcalendar.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record SignInRequest(
        @Schema(example = "lupin") String loginId,
        @Schema(example = "password1234") String loginPassword
) {
}
