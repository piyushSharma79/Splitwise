package com.backend.splitwise.dtos;

import lombok.Data;

@Data
public class SignupRequestDto {
    private String name;
    private String phoneNumber;
    private String password;
}
