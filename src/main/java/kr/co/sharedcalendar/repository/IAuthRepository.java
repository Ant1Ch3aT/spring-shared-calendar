package kr.co.sharedcalendar.repository;

import kr.co.sharedcalendar.auth.UserVo;
import org.springframework.stereotype.Repository;

@Repository
public interface IAuthRepository {
    UserVo GetById(int id);
}
