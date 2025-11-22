package kr.co.sharedcalendar.exception;

import kr.co.sharedcalendar.response.IErrorResponse;
import org.springframework.http.ResponseEntity;

public interface IRenderable {
    ResponseEntity<IErrorResponse> render();
}
