package kr.co.sharedcalendar.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;

@AllArgsConstructor
public class InvalidRequestException extends Exception implements IRenderable {
    private String message;
    private String field;

    @Schema(name = "InvalidRequestExceptionResponse")
    public record Response(@Schema(example = "422") int code, String message, String field) implements IErrorResponse { }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(422)
                .body(new Response(422, message, field));
    }
}
