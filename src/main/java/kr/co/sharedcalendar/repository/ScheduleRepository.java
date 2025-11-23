package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import lombok.NonNull;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.Optional;

public interface ScheduleRepository extends CrudRepository<ScheduleEntity, Long> {
    @EntityGraph(attributePaths = {"members", "members.user"})
    @Override
    @NonNull Optional<ScheduleEntity> findById(@NonNull Long id);
}