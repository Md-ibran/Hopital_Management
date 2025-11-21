package com.talibansari0104.HospitalManagementSystem.dto.insurance;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddInsuranceDto {
    private String policyNumber;

    private String provider;

    private LocalDate validUntil;
}
