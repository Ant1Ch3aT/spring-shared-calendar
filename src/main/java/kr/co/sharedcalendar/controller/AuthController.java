package kr.co.sharedcalendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpSession;
import kr.co.sharedcalendar.exception.LoginFailException;
import kr.co.sharedcalendar.response.LoginResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("login")
    @Operation(summary = "로그인시도", description = "로그인을 시도한다.")
    @ApiResponse(responseCode = "200", description = "로그인 성공", content = @Content(schema = @Schema(implementation = LoginResponse.class)))
    @ApiResponse(responseCode = "400", description = "로그인 실패", content = @Content(schema = @Schema(implementation = LoginFailException.Response.class)))
    public LoginResponse Login(HttpSession session) throws LoginFailException {
        throw new LoginFailException();
    }
}
