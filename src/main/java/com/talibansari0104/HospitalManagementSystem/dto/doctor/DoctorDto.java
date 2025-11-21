package com.talibansari0104.HospitalManagementSystem.dto.doctor;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DoctorDto {
    private Long id;
    private String name;
    private String email;
    private String specialization;
    private LocalDateTime createAt;
}
