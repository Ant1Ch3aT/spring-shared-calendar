package kr.co.sharedcalendar.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class LoginResponse {
    @Schema(example = "200")
    public int code;

    public boolean success;
}