package kr.co.sharedcalendar.service;

import jakarta.validation.constraints.NotNull;
import kr.co.sharedcalendar.vo.SignUpVo;
import org.springframework.stereotype.Service;

@Service
public interface IAuthService {
    long SignUp(@NotNull SignUpVo vo);
}
