package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

@RequiredArgsConstructor
public class ScheduleNotFoundException extends Exception implements IRenderable {
    private final Long id;

    public record Response(int code, Long id, String message) implements IErrorResponse { }

    @Override
    public ResponseEntity<IErrorResponse> render() {
        return ResponseEntity.status(404).body(new Response(404, id, "일정을 찾을 수 없습니다."));
    }
}
