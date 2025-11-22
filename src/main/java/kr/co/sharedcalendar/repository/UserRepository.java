package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserEntity, Long> {
    UserEntity findByLoginId(String loginId);
}