package com.backend.splitwise.dtos;

import lombok.Data;

@Data
public class SignupResponseDto {
    private ResponseStatus responseStatus;
    private int userId;
}
