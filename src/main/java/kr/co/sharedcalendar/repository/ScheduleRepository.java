package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import org.springframework.data.repository.CrudRepository;

public interface ScheduleRepository extends CrudRepository<ScheduleEntity, Long> {
}