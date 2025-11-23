package kr.co.sharedcalendar.vo;

import kr.co.sharedcalendar.entity.UserEntity;

import java.time.Instant;

public record ScheduleModifyVo(
        Long scheduleId,
        UserEntity user,
        String name,
        String description,
        Instant startAt,
        Instant endAt
) {
}
