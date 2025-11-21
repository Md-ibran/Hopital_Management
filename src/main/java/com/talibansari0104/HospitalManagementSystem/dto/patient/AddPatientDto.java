package com.talibansari0104.HospitalManagementSystem.dto.patient;

import com.talibansari0104.HospitalManagementSystem.entity.type.BloodGroupType;
import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class AddPatientDto {
    private String name;
    private String email;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
}
