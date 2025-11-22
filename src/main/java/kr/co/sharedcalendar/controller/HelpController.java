package kr.co.sharedcalendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import kr.co.sharedcalendar.response.HealthResponse;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequestMapping("/api/help")
public class HelpController {
    private Instant bootAt;

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
        bootAt = Instant.now();
    }

    @Operation(summary = "서버 상태 확인", description = "서버 상태를 확인한다.")
    @GetMapping("/health")
    public HealthResponse hello() {
        return HealthResponse.builder()
                .code(200)
                .health(true)
                .uptime(Duration.between(Instant.now(), bootAt))
                .build();
    }
}
