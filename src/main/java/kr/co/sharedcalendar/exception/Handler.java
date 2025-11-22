package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.DefaultErrorResponse;
import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class Handler {

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<IErrorResponse> handleException(Throwable ex) {
        if (ex instanceof IRenderable r) {
            return r.render();
        }

        log.error("Unhandled exception", ex);

        return ResponseEntity
                .status(500)
                .body(new DefaultErrorResponse("INTERNAL_SERVER_ERROR"));
    }
}
