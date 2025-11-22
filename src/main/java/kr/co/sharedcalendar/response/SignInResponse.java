package kr.co.sharedcalendar.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record SignInResponse(@Schema(example = "200") int code, boolean success) { }