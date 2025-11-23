package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.entity.UserEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

import java.util.List;

public interface UserRepository extends CrudRepository<UserEntity, Long> {
    UserEntity findByLoginId(String loginId);

    List<UserEntity> findByLoginIdStartsWithOrNameStartsWith(
            @NonNull String loginId,
            @NonNull String name,
            Pageable pageable
    );

    List<UserEntity> findAll(Pageable pageable);
}