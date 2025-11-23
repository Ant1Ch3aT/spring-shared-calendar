package kr.co.sharedcalendar.service;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.exception.DuplicateException;
import kr.co.sharedcalendar.exception.LoginFailException;
import kr.co.sharedcalendar.vo.SignInVo;
import kr.co.sharedcalendar.vo.SignUpVo;

import java.util.List;

public interface IAuthService {
    long SignUp(@NotNull SignUpVo vo) throws DuplicateException;
    long SignIn(@NotNull SignInVo vo) throws LoginFailException;

    List<UserEntity> retrieve(@Nullable String q);
}
