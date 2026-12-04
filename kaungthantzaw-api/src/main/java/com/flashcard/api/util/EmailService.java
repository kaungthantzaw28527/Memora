package com.flashcard.api.util;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender sender;

    @Value("${spring.mail.username:}")
    private String from;

    public void sendOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        if (from != null && !from.isBlank()) {
            message.setFrom(from);
        }
        message.setTo(to);
        message.setSubject("Flashcard - Email verification code");
        message.setText("Your verification code is: " + otp
                + "\n\nThis code expires in 10 minutes. If you did not request this, ignore this email.");
        sender.send(message);
    }

    public void sendPasswordResetEmail(String to, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        if (from != null && !from.isBlank()) {
            message.setFrom(from);
        }
        message.setTo(to);
        message.setSubject("Flashcard - Password reset");
        message.setText("Use this reset token in the password reset form: " + token
                + "\n\nThis token expires in 15 minutes. If you did not request this, ignore this email.");
        sender.send(message);
    }
}
