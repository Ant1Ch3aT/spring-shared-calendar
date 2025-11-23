package kr.co.sharedcalendar.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record BasicResponse(@Schema(example = "200") int code, boolean success) {
    public final static BasicResponse successResponse = new BasicResponse(200, true);
}
