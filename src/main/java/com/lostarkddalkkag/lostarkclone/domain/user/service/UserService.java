package com.lostarkddalkkag.lostarkclone.domain.user.service;

import com.lostarkddalkkag.lostarkclone.domain.user.dto.request.SignUpRequest;
import com.lostarkddalkkag.lostarkclone.domain.user.dto.response.SignUpResponse;
import com.lostarkddalkkag.lostarkclone.domain.user.entity.EmailVerificationToken;
import com.lostarkddalkkag.lostarkclone.domain.user.entity.User;
import com.lostarkddalkkag.lostarkclone.domain.user.entity.UserRole;
import com.lostarkddalkkag.lostarkclone.domain.user.repository.EmailVerificationTokenRepository;
import com.lostarkddalkkag.lostarkclone.domain.user.repository.UserRepository;
import com.lostarkddalkkag.lostarkclone.domain.user.repository.UserRoleRepository;
import com.lostarkddalkkag.lostarkclone.global.exception.CustomException;
import com.lostarkddalkkag.lostarkclone.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final EmailVerificationTokenRepository tokenRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Value("${email.verification.expiration}")
    private long emailVerificationExpiration;

    /**
     * 회원가입
     */
    @Transactional
    public SignUpResponse signUp(SignUpRequest request) {
        log.info("회원가입 시작: username={}, email={}", request.getUsername(), request.getEmail());

        // 1. 비밀번호 일치 확인
        if (!request.isPasswordMatch()) {
            throw new CustomException(ErrorCode.PASSWORD_MISMATCH);
        }

        // 2. 중복 체크
        validateDuplication(request);

        // 3. 비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // 4. 사용자 생성
        User user = request.toEntity(encodedPassword);
        User savedUser = userRepository.save(user);

        // 5. 기본 USER 역할 부여
        UserRole userRole = UserRole.createUserRole(savedUser);
        userRoleRepository.save(userRole);

        // 6. 이메일 인증 토큰 생성 및 발송
        String token = generateVerificationToken();
        saveVerificationToken(savedUser, token);
        emailService.sendVerificationEmail(savedUser.getEmail(), token);

        log.info("회원가입 완료: userId={}", savedUser.getId());
        return SignUpResponse.from(savedUser);
    }

    /**
     * 이메일 인증
     */
    @Transactional
    public void verifyEmail(String token) {
        log.info("이메일 인증 시작: token={}", token);

        // 1. 토큰 조회
        EmailVerificationToken verificationToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new CustomException(ErrorCode.TOKEN_NOT_FOUND));

        // 2. 토큰 만료 확인
        if (verificationToken.isExpired()) {
            throw new CustomException(ErrorCode.EXPIRED_TOKEN);
        }

        // 3. 이미 인증된 토큰인지 확인
        if (verificationToken.isVerified()) {
            throw new CustomException(ErrorCode.ALREADY_VERIFIED_EMAIL);
        }

        // 4. 사용자 이메일 인증 처리
        User user = verificationToken.getUser();
        user.verifyEmail();

        // 5. 토큰 인증 완료 처리
        verificationToken.verify();

        log.info("이메일 인증 완료: userId={}", user.getId());
    }

    /**
     * 이메일 인증 재발송
     */
    @Transactional
    public void resendVerificationEmail(String email) {
        log.info("이메일 인증 재발송: email={}", email);

        // 1. 사용자 조회
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        // 2. 이미 인증된 사용자인지 확인
        if (user.getIsEmailVerified()) {
            throw new CustomException(ErrorCode.ALREADY_VERIFIED_EMAIL);
        }

        // 3. 기존 토큰 삭제
        tokenRepository.deleteByUser(user);

        // 4. 새 토큰 생성 및 발송
        String token = generateVerificationToken();
        saveVerificationToken(user, token);
        emailService.sendVerificationEmail(user.getEmail(), token);

        log.info("이메일 인증 재발송 완료: userId={}", user.getId());
    }

    /**
     * 아이디 중복 체크
     */
    public boolean checkUsernameDuplicate(String username) {
        return userRepository.existsByUsername(username);
    }

    /**
     * 이메일 중복 체크
     */
    public boolean checkEmailDuplicate(String email) {
        return userRepository.existsByEmail(email);
    }

    /**
     * 닉네임 중복 체크
     */
    public boolean checkNicknameDuplicate(String nickname) {
        return userRepository.existsByNickname(nickname);
    }

    /**
     * 중복 검증 (회원가입 시)
     */
    private void validateDuplication(SignUpRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new CustomException(ErrorCode.DUPLICATE_USERNAME);
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new CustomException(ErrorCode.DUPLICATE_EMAIL);
        }
        if (userRepository.existsByNickname(request.getNickname())) {
            throw new CustomException(ErrorCode.DUPLICATE_NICKNAME);
        }
    }

    /**
     * 인증 토큰 생성
     */
    private String generateVerificationToken() {
        return UUID.randomUUID().toString();
    }

    /**
     * 인증 토큰 저장
     */
    private void saveVerificationToken(User user, String token) {
        EmailVerificationToken verificationToken =
                EmailVerificationToken.createToken(user, token, emailVerificationExpiration);
        tokenRepository.save(verificationToken);
    }
}
