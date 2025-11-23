package kr.co.sharedcalendar.service;

import jakarta.annotation.Nullable;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.exception.DuplicateException;
import kr.co.sharedcalendar.exception.LoginFailException;
import kr.co.sharedcalendar.repository.UserRepository;
import kr.co.sharedcalendar.vo.SignInVo;
import kr.co.sharedcalendar.vo.SignUpVo;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class AuthService implements IAuthService {
    private final UserRepository repository;

    @Override
    public long SignUp(SignUpVo vo) throws DuplicateException {
        UserEntity user = UserEntity.builder()
                .name(vo.name())
                .loginId(vo.loginId())
                .loginPassword(createHash(vo.loginPassword()))
                .build();
        try {
            repository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException("loginId");
        }
        return user.getId();
    }

    @Override
    public long SignIn(SignInVo vo) throws LoginFailException {
        UserEntity user = repository.findByLoginId(vo.loginId()).orElseThrow(LoginFailException::new);

        if (!match(vo.loginPassword(), user.getLoginPassword())) throw new LoginFailException();

        return user.getId();
    }

    @Override
    public List<UserEntity> retrieve(@Nullable String q) {
        if (q == null)
            return repository.findAll(PageRequest.of(0, 30));

        return repository.findByLoginIdStartsWithOrNameStartsWith(q, q, PageRequest.of(0, 30));
    }

    private String createHash(String password)  {
        MessageDigest md;
        try {
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hash);
    }

    private boolean match(String password, String hash)  {
        return Objects.equals(createHash(password), hash);
    }
}
