package com.talibansari0104.HospitalManagementSystem.controller;

import com.talibansari0104.HospitalManagementSystem.dto.department.AddDepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentWIthHod;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDto;
import com.talibansari0104.HospitalManagementSystem.entity.Doctor;
import com.talibansari0104.HospitalManagementSystem.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping("/department")
    public ResponseEntity<DepartmentDto>  addDepartment(@RequestBody AddDepartmentDto addDepartmentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(addDepartmentDto));
    }

    @PutMapping("/department/{department_id}/{doctor_id}")
    public ResponseEntity<DepartmentWIthHod> addHod(@PathVariable Long department_id, @PathVariable Long doctor_id){
        return ResponseEntity.ok(departmentService.addHodInDepartment(department_id, doctor_id));
    }

    @PutMapping("/department/{department_id}")
    public ResponseEntity<DoctorDto> addDoctorInDepartment(@PathVariable("department_id") Long id, DoctorDto doctor){
        return ResponseEntity.ok(departmentService.addDoctor(id, doctor));
    }

    @GetMapping("department/{department_id}/doctors")
    public ResponseEntity<Set<DoctorDto>> getAllDoctorOfADepartment(@PathVariable("department_id") Long id){
        return ResponseEntity.ok(departmentService.getAllDoctors(id));

    }

    @GetMapping("/department/{department_id}/hod")
    public ResponseEntity<DoctorDto> getHodOFDepartment(@PathVariable("department_id") Long id){
        return ResponseEntity.ok(departmentService.getHod(id));
    }


}
