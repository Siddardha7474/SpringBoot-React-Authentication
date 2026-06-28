package com.example.authentication.dto;

import lombok.Data;

@Data
public class ResetOtpRequest {

    private String email;
    private String otp;

}