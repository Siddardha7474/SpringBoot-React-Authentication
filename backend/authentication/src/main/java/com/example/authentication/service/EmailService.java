package com.example.authentication.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // ==========================
    // Registration OTP
    // ==========================
    public void sendOtp(String email, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("Spring Boot Authentication - Email Verification");

        message.setText(
                "Hello,\n\n" +
                "Your One-Time Password (OTP) for Email Verification is:\n\n" +
                otp +
                "\n\nThis OTP is valid for 5 minutes.\n\n" +
                "If you did not request this, please ignore this email.\n\n" +
                "Thank you,\nAuthentication Team"
        );

        mailSender.send(message);
    }

    // ==========================
    // Forgot Password OTP
    // ==========================
    public void sendForgotPasswordOtp(String email, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("Spring Boot Authentication - Password Reset");

        message.setText(
                "Hello,\n\n" +
                "Your One-Time Password (OTP) for Password Reset is:\n\n" +
                otp +
                "\n\nThis OTP is valid for 5 minutes.\n\n" +
                "If you did not request a password reset, please ignore this email.\n\n" +
                "Thank you,\nAuthentication Team"
        );

        mailSender.send(message);
    }
}