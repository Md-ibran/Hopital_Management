package com.talibansari0104.HospitalManagementSystem.service;

import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentWIthHod;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.AddDoctorDto;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDto;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDtoWithDetail;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface DoctorService {
    DoctorDto addDoctor(AddDoctorDto addDoctorDto);

    DoctorDto findDoctorById(Long id);

    List<DoctorDto> getAllDoctor();

    void DeleteDoctorById(Long id);

    DoctorDto updateDoctorById(Long id, Map<String, Object> updates);

    DoctorDtoWithDetail findDoctorWithDetailById(Long id);

    Set<DepartmentWIthHod> getDepartmentsByDoctorId(Long id);
}

