package com.talibansari0104.HospitalManagementSystem.dto.auth;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LoginResponseDto {
    String jwt;
    Long userId;

    public LoginResponseDto(String token, Long id) {
        this.jwt = token;
        this.userId = id;
    }
}
