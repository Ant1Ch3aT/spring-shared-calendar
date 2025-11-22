package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;

@AllArgsConstructor
public class InvalidRequestException extends Exception implements IRenderable {
    private String message;
    private String field;

    @AllArgsConstructor
    public static class Response implements IErrorResponse {
        private String message;
        private String field;
    }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(422)
                .body(new Response(message, field));
    }
}
