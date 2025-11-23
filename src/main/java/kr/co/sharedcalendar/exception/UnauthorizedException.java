package kr.co.sharedcalendar.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import kr.co.sharedcalendar.response.IErrorResponse;
import org.springframework.http.ResponseEntity;

public class UnauthorizedException extends Exception implements IRenderable {

    @Schema(name = "UnauthorizedExceptionResponse")
    public record Response(@Schema(example = "401") int code, String message) implements IErrorResponse { }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(401).body(
                new Response(401,"로그인이 필요한 서비스 입니다.")
        );
    }
}
