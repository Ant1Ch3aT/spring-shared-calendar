package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.entity.ScheduleMemberEntity;
import org.springframework.data.repository.CrudRepository;

public interface ScheduleMemberRepository extends CrudRepository<ScheduleMemberEntity, Long> {
    void deleteByUserIdAndScheduleId(long userId, long scheduleId);
}