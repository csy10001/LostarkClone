package com.lostarkddalkkag.lostarkclone.domain.user.service;

import com.lostarkddalkkag.lostarkclone.global.exception.CustomException;
import com.lostarkddalkkag.lostarkclone.global.exception.ErrorCode;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${email.verification.base-url}")
    private String baseUrl;

    /**
     * 이메일 인증 메일 발송
     */
    @Async
    public void sendVerificationEmail(String toEmail, String token) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(toEmail);
            helper.setSubject("[로스트아크 클론] 이메일 인증을 완료해주세요");

            // 인증 링크 생성
            String verificationLink = baseUrl + "/api/users/verify-email?token=" + token;

            // HTML 템플릿 생성
            String htmlContent = createVerificationEmailContent(verificationLink);

            helper.setText(htmlContent, true);

            mailSender.send(message);
            log.info("이메일 발송 성공: {}", toEmail);

        } catch (MessagingException e) {
            log.error("이메일 발송 실패: {}", toEmail, e);
            throw new CustomException(ErrorCode.EMAIL_SEND_FAILED);
        }
    }

    /**
     * 이메일 인증 HTML 콘텐츠 생성
     */
    private String createVerificationEmailContent(String verificationLink) {
        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <style>
                        body { 
                            font-family: 'Malgun Gothic', sans-serif; 
                            line-height: 1.6; 
                            color: #333; 
                            max-width: 600px;
                            margin: 0 auto;
                            padding: 20px;
                        }
                        .container { 
                            background: #ffffff;
                            border-radius: 10px;
                            overflow: hidden;
                            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                        }
                        .header { 
                            background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); 
                            color: white; 
                            padding: 40px 30px; 
                            text-align: center;
                        }
                        .header h1 {
                            margin: 0;
                            font-size: 28px;
                        }
                        .content { 
                            background: #f9f9f9; 
                            padding: 40px 30px;
                        }
                        .button { 
                            display: inline-block; 
                            padding: 15px 40px; 
                            background: #667eea; 
                            color: white !important; 
                            text-decoration: none; 
                            border-radius: 5px; 
                            font-weight: bold; 
                            margin: 20px 0;
                            transition: background 0.3s;
                        }
                        .button:hover { 
                            background: #5568d3; 
                        }
                        .link-box {
                            background: #fff;
                            padding: 15px;
                            border-radius: 5px;
                            word-break: break-all;
                            margin: 20px 0;
                            border: 1px solid #e0e0e0;
                        }
                        .footer { 
                            text-align: center; 
                            margin-top: 30px; 
                            color: #999; 
                            font-size: 12px;
                            padding: 20px;
                        }
                        .notice {
                            color: #666;
                            font-size: 14px;
                            margin-top: 20px;
                            padding: 15px;
                            background: #fff3cd;
                            border-radius: 5px;
                            border-left: 4px solid #ffc107;
                        }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <div class="header">
                            <h1>🎮 로스트아크 클론</h1>
                            <p style="margin: 10px 0 0 0; font-size: 16px;">회원가입을 환영합니다!</p>
                        </div>
                        <div class="content">
                            <h2 style="color: #333; margin-top: 0;">이메일 인증</h2>
                            <p>안녕하세요!</p>
                            <p>로스트아크 클론에 가입해 주셔서 감사합니다.</p>
                            <p>아래 버튼을 클릭하여 이메일 인증을 완료해주세요.</p>
                            
                            <div style="text-align: center;">
                                <a href="%s" class="button">이메일 인증하기</a>
                            </div>
                            
                            <p style="margin-top: 30px;">버튼이 작동하지 않으면 아래 링크를 복사하여 브라우저에 붙여넣어 주세요:</p>
                            <div class="link-box">
                                %s
                            </div>
                            
                            <div class="notice">
                                <strong>📌 유의사항</strong><br>
                                • 본 메일은 24시간 동안 유효합니다.<br>
                                • 본인이 요청하지 않은 경우 이 메일을 무시하셔도 됩니다.<br>
                                • 보안을 위해 링크를 타인과 공유하지 마세요.
                            </div>
                        </div>
                        <div class="footer">
                            <p>© 2024 LostArk Clone Project. All rights reserved.</p>
                            <p>본 메일은 발신 전용입니다.</p>
                        </div>
                    </div>
                </body>
                </html>
                """.formatted(verificationLink, verificationLink);
    }

    /**
     * 비밀번호 재설정 이메일 발송 (추후 구현)
     */
    @Async
    public void sendPasswordResetEmail(String toEmail, String token) {
        // TODO: 비밀번호 재설정 이메일 발송 구현
        log.info("비밀번호 재설정 이메일 발송: {}", toEmail);
    }
}