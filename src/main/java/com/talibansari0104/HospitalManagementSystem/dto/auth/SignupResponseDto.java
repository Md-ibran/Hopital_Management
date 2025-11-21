package com.talibansari0104.HospitalManagementSystem.dto.auth;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignupResponseDto {
    private Long id;
    private String username;
    private String password;
}
