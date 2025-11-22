package kr.co.sharedcalendar.service;

import jakarta.annotation.PostConstruct;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.repository.UserRepository;
import kr.co.sharedcalendar.vo.SignUpVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@RequiredArgsConstructor
@Service
public class AuthService implements IAuthService {
    private final UserRepository repository;

    @Override
    public long SignUp(SignUpVo vo) {
        UserEntity user = UserEntity.builder()
                .name(vo.getName())
                .loginId(vo.getLoginId())
                .loginPassword(createHash(vo.getLoginPassword()))
                .build();
        repository.save(user);
        return user.getId();
    }

    private String createHash(String password)  {
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hash);
    }
}
