package com.lostarkddalkkag.lostarkclone.domain.user.repository;

import com.lostarkddalkkag.lostarkclone.domain.user.entity.EmailVerificationToken;
import com.lostarkddalkkag.lostarkclone.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface EmailVerificationTokenRepository extends JpaRepository<EmailVerificationToken, Long> {

    /**
     * 토큰으로 인증 토큰 조회
     */
    Optional<EmailVerificationToken> findByToken(String token);

    /**
     * 사용자 ID로 가장 최근 인증 토큰 조회
     */
    Optional<EmailVerificationToken> findTopByUserOrderByCreatedAtDesc(User user);

    /**
     * 만료된 토큰 삭제
     */
    @Modifying
    @Query("DELETE FROM EmailVerificationToken evt WHERE evt.expiresAt < :dateTime")
    void deleteExpiredTokens(@Param("dateTime") LocalDateTime dateTime);

    /**
     * 특정 사용자의 모든 토큰 삭제
     */
    @Modifying
    @Query("DELETE FROM EmailVerificationToken evt WHERE evt.user = :user")
    void deleteByUser(@Param("user") User user);

    /**
     * 사용자의 미인증 토큰 존재 여부 확인
     */
    @Query("SELECT CASE WHEN COUNT(evt) > 0 THEN true ELSE false END FROM EmailVerificationToken evt " +
            "WHERE evt.user = :user AND evt.verifiedAt IS NULL AND evt.expiresAt > :now")
    boolean existsUnverifiedTokenByUser(@Param("user") User user, @Param("now") LocalDateTime now);
}
