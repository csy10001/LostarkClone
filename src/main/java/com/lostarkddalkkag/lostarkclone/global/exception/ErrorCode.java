package com.lostarkddalkkag.lostarkclone.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // ============================================
    // 공통 에러 (C)
    // ============================================
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C001", "잘못된 입력값입니다"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "C002", "인증이 필요합니다"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "C003", "권한이 없습니다"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "C004", "리소스를 찾을 수 없습니다"),
    RESOURCE_CONFLICT(HttpStatus.CONFLICT, "C005", "리소스 충돌이 발생했습니다"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C006", "서버 내부 오류가 발생했습니다"),

    // ============================================
    // 회원 관련 에러 (U)
    // ============================================
    // 400 Bad Request
    PASSWORD_MISMATCH(HttpStatus.BAD_REQUEST, "U002", "비밀번호가 일치하지 않습니다"),
    INVALID_EMAIL_FORMAT(HttpStatus.BAD_REQUEST, "U003", "올바르지 않은 이메일 형식입니다"),
    INVALID_PASSWORD_FORMAT(HttpStatus.BAD_REQUEST, "U004", "비밀번호 형식이 올바르지 않습니다"),
    CURRENT_PASSWORD_INCORRECT(HttpStatus.BAD_REQUEST, "U005", "현재 비밀번호가 일치하지 않습니다"),

    // 401 Unauthorized
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "U003", "유효하지 않은 토큰입니다"),
    EXPIRED_TOKEN(HttpStatus.UNAUTHORIZED, "U004", "만료된 토큰입니다"),
    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "U006", "아이디 또는 비밀번호가 일치하지 않습니다"),

    // 403 Forbidden
    ACCOUNT_SUSPENDED(HttpStatus.FORBIDDEN, "U007", "정지된 계정입니다"),
    ACCOUNT_DELETED(HttpStatus.FORBIDDEN, "U008", "탈퇴한 계정입니다"),

    // 404 Not Found
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "U101", "사용자를 찾을 수 없습니다"),
    TOKEN_NOT_FOUND(HttpStatus.NOT_FOUND, "U102", "인증 토큰을 찾을 수 없습니다"),

    // 409 Conflict
    DUPLICATE_USERNAME(HttpStatus.CONFLICT, "U201", "이미 사용 중인 아이디입니다"),
    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "U202", "이미 사용 중인 이메일입니다"),
    DUPLICATE_NICKNAME(HttpStatus.CONFLICT, "U203", "이미 사용 중인 닉네임입니다"),
    ALREADY_VERIFIED_EMAIL(HttpStatus.CONFLICT, "U204", "이미 인증된 이메일입니다"),

    // 500 Internal Server Error
    EMAIL_SEND_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "U301", "이메일 전송에 실패했습니다"),

    // ============================================
    // 캐릭터 관련 에러 (CH)
    // ============================================
    CHARACTER_NOT_FOUND(HttpStatus.NOT_FOUND, "CH101", "캐릭터를 찾을 수 없습니다"),
    FAVORITE_NOT_FOUND(HttpStatus.NOT_FOUND, "CH102", "즐겨찾기를 찾을 수 없습니다"),
    ALREADY_FAVORITED(HttpStatus.CONFLICT, "CH201", "이미 즐겨찾기에 등록된 캐릭터입니다"),
    EXTERNAL_API_ERROR(HttpStatus.SERVICE_UNAVAILABLE, "CH301", "외부 API 호출에 실패했습니다"),

    // ============================================
    // 게시판 관련 에러 (B)
    // ============================================
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "B101", "게시글을 찾을 수 없습니다"),
    COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "B102", "댓글을 찾을 수 없습니다"),
    BOARD_NOT_FOUND(HttpStatus.NOT_FOUND, "B103", "게시판을 찾을 수 없습니다"),
    NOT_AUTHOR(HttpStatus.FORBIDDEN, "B301", "작성자만 수정/삭제할 수 있습니다"),

    // ============================================
    // 아이템/거래소 관련 에러 (M)
    // ============================================
    ITEM_NOT_FOUND(HttpStatus.NOT_FOUND, "M101", "아이템을 찾을 수 없습니다"),
    ITEM_FAVORITE_NOT_FOUND(HttpStatus.NOT_FOUND, "M102", "관심 아이템을 찾을 수 없습니다"),
    ALREADY_ITEM_FAVORITED(HttpStatus.CONFLICT, "M201", "이미 관심 등록된 아이템입니다");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
