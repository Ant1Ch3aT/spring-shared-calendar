package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;

public class UnauthorizedException extends Exception implements IRenderable {
    @AllArgsConstructor
    public static class Response implements IErrorResponse {
        public String message;
    }
    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(401).body(
                new LoginFailException.Response("로그인이 필요한 서비스 입니다.")
        );
    }
}
