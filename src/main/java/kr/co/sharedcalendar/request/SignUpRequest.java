package kr.co.sharedcalendar.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SignUpRequest {
    @Schema(example = "최선진")
    private String name;

    @Schema(example = "lupin")
    private String loginId;

    @Schema(example = "password1234")
    private String loginPassword;
}
