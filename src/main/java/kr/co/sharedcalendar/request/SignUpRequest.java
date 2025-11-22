package kr.co.sharedcalendar.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record SignUpRequest(
        @Schema(example = "최선진") String name,
        @Schema(example = "lupin") String loginId,
        @Schema(example = "password1234") String loginPassword
) {
}
