package com.lostarkddalkkag.lostarkclone.domain.user.controller;

import com.lostarkddalkkag.lostarkclone.domain.user.dto.request.SignUpRequest;
import com.lostarkddalkkag.lostarkclone.domain.user.dto.response.SignUpResponse;
import com.lostarkddalkkag.lostarkclone.domain.user.service.UserService;
import com.lostarkddalkkag.lostarkclone.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 회원가입
     * POST /api/users/signup
     */
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<SignUpResponse>> signUp(@Valid @RequestBody SignUpRequest request) {
        log.info("회원가입 요청: username={}", request.getUsername());

        SignUpResponse response = userService.signUp(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("회원가입이 완료되었습니다. 이메일을 확인하여 인증을 완료해주세요.", response));
    }

    /**
     * 이메일 인증
     * GET /api/users/verify-email?token=xxxxx
     */
    @GetMapping("/verify-email")
    public ResponseEntity<ApiResponse<Void>> verifyEmail(@RequestParam String token) {
        log.info("이메일 인증 요청: token={}", token);

        userService.verifyEmail(token);

        return ResponseEntity.ok(ApiResponse.success("이메일 인증이 완료되었습니다"));
    }

    /**
     * 이메일 인증 재발송
     * POST /api/users/resend-verification?email=test@example.com
     */
    @PostMapping("/resend-verification")
    public ResponseEntity<ApiResponse<Void>> resendVerificationEmail(@RequestParam String email) {
        log.info("이메일 인증 재발송 요청: email={}", email);

        userService.resendVerificationEmail(email);

        return ResponseEntity.ok(ApiResponse.success("인증 이메일이 재발송되었습니다"));
    }

    /**
     * 아이디 중복 체크
     * GET /api/users/check/username?value=testuser
     */
    @GetMapping("/check/username")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> checkUsername(@RequestParam String value) {
        log.info("아이디 중복 체크: username={}", value);

        boolean isDuplicate = userService.checkUsernameDuplicate(value);

        Map<String, Boolean> result = new HashMap<>();
        result.put("isDuplicate", isDuplicate);
        result.put("available", !isDuplicate);

        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 이메일 중복 체크
     * GET /api/users/check/email?value=test@example.com
     */
    @GetMapping("/check/email")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> checkEmail(@RequestParam String value) {
        log.info("이메일 중복 체크: email={}", value);

        boolean isDuplicate = userService.checkEmailDuplicate(value);

        Map<String, Boolean> result = new HashMap<>();
        result.put("isDuplicate", isDuplicate);
        result.put("available", !isDuplicate);

        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 닉네임 중복 체크
     * GET /api/users/check/nickname?value=테스트유저
     */
    @GetMapping("/check/nickname")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> checkNickname(@RequestParam String value) {
        log.info("닉네임 중복 체크: nickname={}", value);

        boolean isDuplicate = userService.checkNicknameDuplicate(value);

        Map<String, Boolean> result = new HashMap<>();
        result.put("isDuplicate", isDuplicate);
        result.put("available", !isDuplicate);

        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * Health Check
     * GET /api/users/health
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        return ResponseEntity.ok(ApiResponse.success("User API is running"));
    }
}