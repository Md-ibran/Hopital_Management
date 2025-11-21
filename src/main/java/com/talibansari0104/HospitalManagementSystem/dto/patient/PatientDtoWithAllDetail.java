package com.talibansari0104.HospitalManagementSystem.dto.patient;

import com.talibansari0104.HospitalManagementSystem.entity.Appointment;
import com.talibansari0104.HospitalManagementSystem.entity.Insurance;
import com.talibansari0104.HospitalManagementSystem.entity.type.BloodGroupType;
import lombok.Data;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PatientDtoWithAllDetail {
    private Long id;

    private String name;

    private String email;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;

    private LocalDateTime createdAt;

    private Insurance insurance;

    private List<Appointment> appointments;
}
