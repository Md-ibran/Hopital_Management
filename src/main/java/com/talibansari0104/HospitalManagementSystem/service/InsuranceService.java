package com.talibansari0104.HospitalManagementSystem.service;

import com.talibansari0104.HospitalManagementSystem.dto.insurance.AddInsuranceDto;
import com.talibansari0104.HospitalManagementSystem.dto.insurance.InsuranceDto;

import java.util.List;
import java.util.Map;

public interface InsuranceService {
    InsuranceDto createInsurance(Long id, AddInsuranceDto addInsuranceDto);

    List<InsuranceDto> getAllInsurances();

    InsuranceDto findByPatientId(Long id);

    void deleteById(Long id);

    InsuranceDto updateById(Long id, Map<String, Object> updates);
}
