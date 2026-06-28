package com.example.authentication.dto;

import lombok.Data;

@Data
public class VerifyForgotOtpRequest {

    private String email;

    private String otp;

}