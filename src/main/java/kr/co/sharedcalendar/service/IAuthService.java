package kr.co.sharedcalendar.service;

import jakarta.validation.constraints.NotNull;
import kr.co.sharedcalendar.exception.DuplicateException;
import kr.co.sharedcalendar.exception.LoginFailException;
import kr.co.sharedcalendar.vo.SignInVo;
import kr.co.sharedcalendar.vo.SignUpVo;
import org.springframework.stereotype.Service;

@Service
public interface IAuthService {
    long SignUp(@NotNull SignUpVo vo) throws DuplicateException;
    long SignIn(@NotNull SignInVo vo) throws LoginFailException;
}
