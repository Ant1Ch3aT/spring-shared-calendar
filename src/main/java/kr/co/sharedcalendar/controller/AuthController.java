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

import java.util.List;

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

    public record SignUpRequest(
            @Schema(example = "최선진") String name,
            @Schema(example = "lupin") String loginId,
            @Schema(example = "password1234") String loginPassword
    ) {
    }

    public record UserResponse(@Schema(example = "200") int code, User user) { }
    public record UserCollectResponse(@Schema(example = "200") int code, List<User> user) { }

    public record User(Long id, @Schema(example = "최선진") String name, @Schema(example = "lupin") String loginId) {
        public static User create(UserEntity entity) {
            return new User(entity.getId(), entity.getName(), entity.getLoginId());
        }
    }

    @PostMapping("sign-in")
    @Operation(summary = "로그인", description = "로그인을 시도한다.")
    @ApiResponse(responseCode = "200", description = "로그인 성공", content = @Content(schema = @Schema(implementation = BasicResponse.class)))
    @ApiResponse(responseCode = "400", description = "로그인 실패", content = @Content(schema = @Schema(implementation = LoginFailException.Response.class)))
    public BasicResponse signIn(@RequestBody SignInRequest request, HttpSession session) throws LoginFailException {
        SignInVo vo = new SignInVo(request.loginId(), request.loginPassword());
        Long userId = service.SignIn(vo);
        session.setAttribute(sessionId, userId);
        return BasicResponse.successResponse;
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
        return BasicResponse.successResponse;
    }

    @PostMapping("logout")
    @Operation(summary = "로그아웃", description = "로그아웃을 시도한다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = BasicResponse.class)))
    public BasicResponse logout(HttpSession session) {
        session.removeAttribute(sessionId);
        return BasicResponse.successResponse;
    }

    @GetMapping("@me")
    @Operation(summary = "로그인된 회원 조회", description = "로그인된 회원 조회을 시도한다.")
    @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    public UserResponse me(@Auth UserEntity user) {
        return new UserResponse(
                200,
                User.create(user)
        );
    }

    @GetMapping
    @Operation(summary = "회원 검색", description = "id 또는 이름이 q로 시작하는 회원을 30개 조회한다.")
    @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = UserCollectResponse.class)))
    public UserCollectResponse retrieve(@RequestParam(required = false) String q) {
        return new UserCollectResponse(
                200,
                service.retrieve(q)
                        .stream()
                        .map(User::create)
                        .toList()
        );
    }
}
