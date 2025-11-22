package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.IErrorResponse;
import org.springframework.http.ResponseEntity;

public class LoginFailException extends Exception implements IRenderable {

    public record Response(int code, String message) implements IErrorResponse {
    }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(400).body(
                new Response(400, "로그인정보가 일치하지 않습니다.")
        );
    }
}
