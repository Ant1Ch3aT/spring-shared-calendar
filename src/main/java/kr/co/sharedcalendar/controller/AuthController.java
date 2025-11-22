package kr.co.sharedcalendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpSession;
import kr.co.sharedcalendar.exception.InvalidRequestException;
import kr.co.sharedcalendar.exception.LoginFailException;
import kr.co.sharedcalendar.request.SignUpRequest;
import kr.co.sharedcalendar.response.SignInResponse;
import kr.co.sharedcalendar.response.SignUpResponse;
import kr.co.sharedcalendar.service.IAuthService;
import kr.co.sharedcalendar.vo.SignUpVo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final IAuthService service;

    @PostMapping("sign-in")
    @Operation(summary = "로그인 시도", description = "로그인을 시도한다.")
    @ApiResponse(responseCode = "200", description = "로그인 성공", content = @Content(schema = @Schema(implementation = SignInResponse.class)))
    @ApiResponse(responseCode = "400", description = "로그인 실패", content = @Content(schema = @Schema(implementation = LoginFailException.Response.class)))
    public SignInResponse signIn(HttpSession session) throws LoginFailException {
        throw new LoginFailException();
    }

    @PostMapping("sign-up")
    @Operation(summary = "회원가입 시도", description = "회원가입을 시도한다. 회원 가입 성공시 로그인 된다.")
    @ApiResponse(responseCode = "200", description = "회원가입 성공", content = @Content(schema = @Schema(implementation = SignInResponse.class)))
    @ApiResponse(responseCode = "422", description = "유효성 검사 실패 성공", content = @Content(schema = @Schema(implementation = InvalidRequestException.Response.class)))
    public SignUpResponse signUp(@RequestBody SignUpRequest request, HttpSession session) throws InvalidRequestException {
        SignUpVo vo = new SignUpVo(request.getName(), request.getLoginId(), request.getLoginPassword());
        Long userId = service.SignUp(vo);
        session.setAttribute("user_id", userId);
        return new SignUpResponse(200, true);
    }
}
