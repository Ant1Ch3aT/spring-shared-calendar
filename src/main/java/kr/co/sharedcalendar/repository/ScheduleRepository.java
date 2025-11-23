package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import kr.co.sharedcalendar.entity.UserEntity;
import lombok.NonNull;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends CrudRepository<ScheduleEntity, Long> {
    @EntityGraph(attributePaths = {"members", "members.user"})
    @Override
    @NonNull Optional<ScheduleEntity> findById(@NonNull Long id);

    @EntityGraph(attributePaths = {"members", "members.user"})
    @NonNull List<ScheduleEntity> findByUserAndDeletedAtIsNotNullOrderByIdDesc(@NonNull UserEntity user);

    @EntityGraph(attributePaths = {"members", "members.user"})
    @NonNull List<ScheduleEntity> findByStartAtBeforeAndEndAtAfterAndDeletedAtNullAndUser(
            @NonNull Instant startAt,
            @NonNull Instant endAt,
            @NonNull UserEntity user
    );

    @EntityGraph(attributePaths = {"members", "members.user"})
    @NonNull List<ScheduleEntity> findByStartAtBeforeAndEndAtAfterAndMembers_UserAndDeletedAtNull(
            @NonNull Instant startAt,
            @NonNull Instant endAt,
            @NonNull UserEntity user
    );
}