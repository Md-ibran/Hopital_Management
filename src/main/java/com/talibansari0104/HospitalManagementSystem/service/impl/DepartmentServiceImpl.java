package com.talibansari0104.HospitalManagementSystem.service.impl;

import com.talibansari0104.HospitalManagementSystem.dto.department.AddDepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentWIthHod;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDto;
import com.talibansari0104.HospitalManagementSystem.entity.Department;
import com.talibansari0104.HospitalManagementSystem.entity.Doctor;
import com.talibansari0104.HospitalManagementSystem.repository.DepartmentRepository;
import com.talibansari0104.HospitalManagementSystem.repository.DoctorRepository;
import com.talibansari0104.HospitalManagementSystem.service.DepartmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final ModelMapper modelMapper;
    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;
    @Override
    public DepartmentDto createDepartment(AddDepartmentDto addDepartmentDto) {
        Department department = new Department();
        modelMapper.map(addDepartmentDto, department);
        Department savedDepartment = departmentRepository.save(department);
        return modelMapper.map(savedDepartment, DepartmentDto.class);
    }

    @Override
    public DepartmentWIthHod addHodInDepartment(Long departmentId, Long doctorId) {
        Department department = departmentRepository.findById(departmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        department.setHeadDoctor(doctor);
        doctor.setDepartments(Set.of(department));
        doctor.setHeadOf(department);
        doctorRepository.save(doctor);
        Department savedDepartment = departmentRepository.save(department);
        return modelMapper.map(savedDepartment, DepartmentWIthHod.class);
    }

    @Override
    public DoctorDto addDoctor(Long id, DoctorDto doctor) {
        Doctor doctor1 = doctorRepository.findById(doctor.getId()).orElseThrow();
        Department department = departmentRepository.findById(id).orElseThrow();
        department.setDoctors(Set.of(doctor1));
        doctor1.setDepartments(Set.of(department));
        departmentRepository.save(department);
        Doctor save = doctorRepository.save(doctor1);
        return modelMapper.map(save, DoctorDto.class);
    }

    @Override
    @Transactional
    public Set<DoctorDto> getAllDoctors(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow();
        Set<Doctor> doctors = department.getDoctors();
        List<DoctorDto> list = doctors.stream().map(doctor -> modelMapper.map(doctor, DoctorDto.class)).toList();
        return new HashSet<>(list);
    }

    @Override
    @Transactional
    public DoctorDto getHod(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow();
        Doctor headDoctor = department.getHeadDoctor();
        return modelMapper.map(headDoctor, DoctorDto.class);
    }
}
