package com.lostarkddalkkag.lostarkclone.domain.user.dto.request;

import com.lostarkddalkkag.lostarkclone.domain.user.entity.User;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignUpRequest {

    @NotBlank(message = "아이디는 필수입니다")
    @Size(min = 4, max = 20, message = "아이디는 4~20자여야 합니다")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "아이디는 영문, 숫자, 언더스코어만 사용 가능합니다")
    private String username;

    @NotBlank(message = "이메일은 필수입니다")
    @Email(message = "올바른 이메일 형식이 아닙니다")
    private String email;

    @NotBlank(message = "비밀번호는 필수입니다")
    @Size(min = 8, max = 20, message = "비밀번호는 8~20자여야 합니다")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]+$",
            message = "비밀번호는 대소문자, 숫자, 특수문자를 각각 하나 이상 포함해야 합니다"
    )
    private String password;

    @NotBlank(message = "비밀번호 확인은 필수입니다")
    private String passwordConfirm;

    @NotBlank(message = "닉네임은 필수입니다")
    @Size(min = 2, max = 20, message = "닉네임은 2~20자여야 합니다")
    private String nickname;

    @Pattern(regexp = "^\\d{3}-\\d{3,4}-\\d{4}$", message = "전화번호 형식이 올바르지 않습니다 (예: 010-1234-5678)")
    private String phoneNumber;

    @Past(message = "생년월일은 과거 날짜여야 합니다")
    private LocalDate birthDate;

    private User.Gender gender;

    @AssertTrue(message = "이용약관에 동의해야 합니다")
    private Boolean termsAgreed;

    @AssertTrue(message = "개인정보처리방침에 동의해야 합니다")
    private Boolean privacyAgreed;

    private Boolean marketingAgreed;

    // 비밀번호 일치 확인
    public boolean isPasswordMatch() {
        return password != null && password.equals(passwordConfirm);
    }

    // Entity 변환 메서드
    public User toEntity(String encodedPassword) {
        return User.builder()
                .username(this.username)
                .email(this.email)
                .password(encodedPassword)
                .nickname(this.nickname)
                .phoneNumber(this.phoneNumber)
                .birthDate(this.birthDate)
                .gender(this.gender)
                .termsAgreed(this.termsAgreed)
                .privacyAgreed(this.privacyAgreed)
                .marketingAgreed(this.marketingAgreed != null ? this.marketingAgreed : false)
                .build();
    }
}
