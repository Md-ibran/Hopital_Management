package com.talibansari0104.HospitalManagementSystem.service;

import com.talibansari0104.HospitalManagementSystem.dto.patient.AddPatientDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.PatientDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.PatientDtoWithAllDetail;

import java.util.List;
import java.util.Map;


public interface PatientService {
    PatientDto registerPatient(AddPatientDto addPatientDto);

    PatientDto getPatientById(Long id);

    void deletePatientById(Long id);

    List<PatientDto> getAllPatient();

    PatientDtoWithAllDetail getPatientDetail(Long id);
    PatientDto updatePatientById(Long id, Map<String, Object> updates);
}
