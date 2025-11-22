package kr.co.sharedcalendar.response;

import java.time.Duration;

public record HealthResponse(int code, boolean health, Duration uptime) { }
