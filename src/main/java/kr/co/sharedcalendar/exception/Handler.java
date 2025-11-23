package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.DefaultErrorResponse;
import kr.co.sharedcalendar.response.IErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@ControllerAdvice
public class Handler {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<IErrorResponse> handleNotFound(NoResourceFoundException ex) {
        return ResponseEntity
                .status(400)
                .body(new DefaultErrorResponse(400, "Not Found"));
    }

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<IErrorResponse> handleException(Throwable ex) {
        if (ex instanceof IRenderable r) {
            return r.render();
        }

        log.error("Unhandled exception", ex);

        return ResponseEntity
                .status(500)
                .body(new DefaultErrorResponse(500, "INTERNAL_SERVER_ERROR"));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<IErrorResponse> handleMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity
                .status(404)
                .body(new DefaultErrorResponse(404, "resource not found"));
    }

}
