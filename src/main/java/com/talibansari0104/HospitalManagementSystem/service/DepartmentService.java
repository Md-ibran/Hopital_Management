package com.talibansari0104.HospitalManagementSystem.service;

import com.talibansari0104.HospitalManagementSystem.dto.department.AddDepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentWIthHod;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDto;

import java.util.Set;

public interface DepartmentService {
    DepartmentDto createDepartment(AddDepartmentDto addDepartmentDto);

    DepartmentWIthHod addHodInDepartment(Long departmentId, Long doctorId);

    DoctorDto addDoctor(Long id, DoctorDto doctor);

    Set<DoctorDto> getAllDoctors(Long id);

    DoctorDto getHod(Long id);
}
