package kr.co.sharedcalendar.response;

import lombok.Builder;

import java.time.Duration;

@Builder
public class HealthResponse {
    public int code;
    public boolean health;
    public Duration uptime;
}
