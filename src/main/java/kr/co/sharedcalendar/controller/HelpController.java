package kr.co.sharedcalendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import kr.co.sharedcalendar.response.BasicResponse;
import kr.co.sharedcalendar.service.IMockService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/help")
public class HelpController {
    private final IMockService mockService;
    private Instant bootAt;

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
        bootAt = Instant.now();
    }

    @Operation(summary = "서버 상태 확인", description = "서버 상태를 확인한다.")
    @GetMapping("/health")
    public HealthResponse hello() {
        return new HealthResponse(
                200, true, Duration.between(Instant.now(), bootAt)
        );
    }

    public record HealthResponse(
            int code,
            boolean health,
            Duration uptime
    ) {
    }

    @Operation(summary = "샘플 데이터 생성", description = "샘플 데이터 생성.")
    @PostMapping("/mock")
    public BasicResponse mock() {
        mockService.run();
        return BasicResponse.successResponse;
    }
}
