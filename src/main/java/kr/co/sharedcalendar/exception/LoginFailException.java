package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;

public class LoginFailException extends Exception implements IRenderable {

    @AllArgsConstructor
    public static class Response implements IErrorResponse {
        public String message;
    }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(400).body(
                new Response("로그인정보가 일치하지 않습니다.")
        );
    }
}
