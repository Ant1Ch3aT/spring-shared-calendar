package kr.co.sharedcalendar.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.exception.UnauthorizedException;
import kr.co.sharedcalendar.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Service
@RequiredArgsConstructor
public class AuthResolver implements HandlerMethodArgumentResolver {
    private final UserRepository repository;

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(Auth.class);
    }

    @Override
    public UserEntity resolveArgument(
            @Nullable MethodParameter parameter,
            @Nullable ModelAndViewContainer mavContainer,
            NativeWebRequest webRequest,
            @Nullable WebDataBinderFactory binderFactory
    ) throws Exception {
        HttpServletRequest servletRequest = webRequest.getNativeRequest(HttpServletRequest.class);
        if (servletRequest == null) throw new UnauthorizedException();
        HttpSession session = servletRequest.getSession(false);
        if (session == null) throw new UnauthorizedException();
        long userId = (Long) session.getAttribute("user_id");
        return repository.findById(userId)
                .orElseThrow(UnauthorizedException::new);
    }
}
