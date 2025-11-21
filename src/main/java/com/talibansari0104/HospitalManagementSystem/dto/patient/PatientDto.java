package com.talibansari0104.HospitalManagementSystem.dto.patient;

import com.talibansari0104.HospitalManagementSystem.entity.type.BloodGroupType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientDto {
    private Long id;
    private String name;
    private String email;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
    private LocalDateTime createdAt;
}
