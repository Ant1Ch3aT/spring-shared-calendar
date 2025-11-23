package kr.co.sharedcalendar.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

@RequiredArgsConstructor
public class UserNotFoundException extends Exception implements IRenderable {
    private final Long id;

    @Schema(name = "UserNotFoundExceptionResponse")
    public record Response(int code, Long id, @Schema(example = "사용자를 찾을 수 없습니다.") String message) implements IErrorResponse { }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(404).body(new Response(404, id, "사용자를 찾을 수 없습니다."));
    }
}
