package kr.co.sharedcalendar.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

@RequiredArgsConstructor
public class DuplicateException extends Exception implements IRenderable {
    private final String fieldName;

    @Schema(name = "DuplicateExceptionResponse")
    public record Response(@Schema(example = "400") int status, String message, String field) implements IErrorResponse {}

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(400).body(
                new Response(400, fieldName + " 중복되었습니다.", fieldName)
        );
    }
}
