package com.example.authentication.dto;

import lombok.Data;

@Data
public class OtpRequest {

    private String email;

    private String otp;

}