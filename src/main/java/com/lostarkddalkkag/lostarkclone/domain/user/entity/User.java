package com.lostarkddalkkag.lostarkclone.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true, length = 50)
    private String nickname;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Gender gender;

    @Column(name = "profile_image_url", length = 500)
    private String profileImageUrl;

    // 계정 상태
    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "is_email_verified")
    @Builder.Default
    private Boolean isEmailVerified = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_status")
    @Builder.Default
    private AccountStatus accountStatus = AccountStatus.ACTIVE;

    // 약관 동의
    @Column(name = "terms_agreed")
    @Builder.Default
    private Boolean termsAgreed = false;

    @Column(name = "privacy_agreed")
    @Builder.Default
    private Boolean privacyAgreed = false;

    @Column(name = "marketing_agreed")
    @Builder.Default
    private Boolean marketingAgreed = false;

    // 타임스탬프
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // 비즈니스 메서드
    public void verifyEmail() {
        this.isEmailVerified = true;
    }

    public void updateLastLoginAt() {
        this.lastLoginAt = LocalDateTime.now();
    }

    public void updatePassword(String newPassword) {
        this.password = newPassword;
    }

    public void updateProfile(String nickname, String phoneNumber, LocalDate birthDate,
                              Gender gender, String profileImageUrl) {
        if (nickname != null && !nickname.isBlank()) this.nickname = nickname;
        if (phoneNumber != null) this.phoneNumber = phoneNumber;
        if (birthDate != null) this.birthDate = birthDate;
        if (gender != null) this.gender = gender;
        if (profileImageUrl != null) this.profileImageUrl = profileImageUrl;
    }

    public void suspend() {
        this.accountStatus = AccountStatus.SUSPENDED;
        this.isActive = false;
    }

    public void activate() {
        this.accountStatus = AccountStatus.ACTIVE;
        this.isActive = true;
    }

    public void delete() {
        this.accountStatus = AccountStatus.DELETED;
        this.isActive = false;
        this.deletedAt = LocalDateTime.now();
    }

    public enum Gender {
        MALE, FEMALE, OTHER
    }

    public enum AccountStatus {
        ACTIVE, SUSPENDED, DELETED
    }
}
