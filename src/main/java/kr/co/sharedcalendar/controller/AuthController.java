package kr.co.sharedcalendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpSession;
import kr.co.sharedcalendar.auth.Auth;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.exception.DuplicateException;
import kr.co.sharedcalendar.exception.InvalidRequestException;
import kr.co.sharedcalendar.exception.LoginFailException;
import kr.co.sharedcalendar.request.SignInRequest;
import kr.co.sharedcalendar.request.SignUpRequest;
import kr.co.sharedcalendar.response.SignInResponse;
import kr.co.sharedcalendar.response.SignUpResponse;
import kr.co.sharedcalendar.response.UserResponse;
import kr.co.sharedcalendar.service.IAuthService;
import kr.co.sharedcalendar.vo.SignInVo;
import kr.co.sharedcalendar.vo.SignUpVo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final IAuthService service;

    private final String sessionId = "user_id";

    @PostMapping("sign-in")
    @Operation(summary = "로그인", description = "로그인을 시도한다.")
    @ApiResponse(responseCode = "200", description = "로그인 성공", content = @Content(schema = @Schema(implementation = SignInResponse.class)))
    @ApiResponse(responseCode = "400", description = "로그인 실패", content = @Content(schema = @Schema(implementation = LoginFailException.Response.class)))
    public SignInResponse signIn(@RequestBody SignInRequest request, HttpSession session) throws LoginFailException {
        SignInVo vo = new SignInVo(request.loginId(), request.loginPassword());
        Long userId = service.SignIn(vo);
        session.setAttribute(sessionId, userId);
        return new SignInResponse(200, true);
    }

    @PostMapping("sign-up")
    @Operation(summary = "회원가입", description = "회원가입을 시도한다. 회원 가입 성공시 로그인 된다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = SignInResponse.class)))
    @ApiResponse(responseCode = "400", description = "ID 중복", content = @Content(schema = @Schema(implementation = DuplicateException.Response.class)))
    @ApiResponse(responseCode = "422", description = "유효성 검사 실패 성공", content = @Content(schema = @Schema(implementation = InvalidRequestException.Response.class)))
    public SignUpResponse signUp(@RequestBody SignUpRequest request, HttpSession session) throws InvalidRequestException, DuplicateException {
        SignUpVo vo = new SignUpVo(request.name(), request.loginId(), request.loginPassword());
        Long userId = service.SignUp(vo);
        session.setAttribute(sessionId, userId);
        return new SignUpResponse(200, true);
    }

    @PostMapping("logout")
    @Operation(summary = "로그아웃", description = "로그아웃을 시도한다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = SignInResponse.class)))
    public SignUpResponse logout(HttpSession session) {
        session.removeAttribute(sessionId);
        return new SignUpResponse(200, true);
    }

    @GetMapping("@me")
    @Operation(summary = "로그인된 회원 조회", description = "로그인된 회원 조회을 시도한다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = SignInResponse.class)))
    public UserResponse me(@Auth UserEntity user) {
        return new UserResponse(200, UserResponse.User.create(user));
    }
}
