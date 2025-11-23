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
import kr.co.sharedcalendar.exception.UnauthorizedException;
import kr.co.sharedcalendar.response.BasicResponse;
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

    public record SignInRequest(
            @Schema(example = "lupin") String loginId,
            @Schema(example = "password1234") String loginPassword
    ) {
    }

    @PostMapping("sign-in")
    @Operation(summary = "로그인", description = "로그인을 시도한다.")
    @ApiResponse(responseCode = "200", description = "로그인 성공", content = @Content(schema = @Schema(implementation = BasicResponse.class)))
    @ApiResponse(responseCode = "400", description = "로그인 실패", content = @Content(schema = @Schema(implementation = LoginFailException.Response.class)))
    public BasicResponse signIn(@RequestBody SignInRequest request, HttpSession session) throws LoginFailException {
        SignInVo vo = new SignInVo(request.loginId(), request.loginPassword());
        Long userId = service.SignIn(vo);
        session.setAttribute(sessionId, userId);
        return new BasicResponse(200, true);
    }

    public record SignUpRequest(
            @Schema(example = "최선진") String name,
            @Schema(example = "lupin") String loginId,
            @Schema(example = "password1234") String loginPassword
    ) {
    }

    @PostMapping("sign-up")
    @Operation(summary = "회원가입", description = "회원가입을 시도한다. 회원 가입 성공시 로그인 된다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = BasicResponse.class)))
    @ApiResponse(responseCode = "400", description = "ID 중복", content = @Content(schema = @Schema(implementation = DuplicateException.Response.class)))
    @ApiResponse(responseCode = "422", description = "유효성 검사 실패 성공", content = @Content(schema = @Schema(implementation = InvalidRequestException.Response.class)))
    public BasicResponse signUp(@RequestBody SignUpRequest request, HttpSession session) throws InvalidRequestException, DuplicateException {
        SignUpVo vo = new SignUpVo(request.name(), request.loginId(), request.loginPassword());
        Long userId = service.SignUp(vo);
        session.setAttribute(sessionId, userId);
        return new BasicResponse(200, true);
    }

    @PostMapping("logout")
    @Operation(summary = "로그아웃", description = "로그아웃을 시도한다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = BasicResponse.class)))
    public BasicResponse logout(HttpSession session) {
        session.removeAttribute(sessionId);
        return new BasicResponse(200, true);
    }

    @GetMapping("@me")
    @Operation(summary = "로그인된 회원 조회", description = "로그인된 회원 조회을 시도한다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    public UserResponse me(@Auth UserEntity user) {
        return new UserResponse(
                200,
                new UserResponse.User(
                        user.getId(),
                        user.getLoginId()
                )
        );
    }

    public record UserResponse(
            @Schema(example = "200") int code,
            User user
    ) {
        public record User(
                Long id,
                @Schema(example = "lupin") String loginId
        ) {
        }
    }
}
