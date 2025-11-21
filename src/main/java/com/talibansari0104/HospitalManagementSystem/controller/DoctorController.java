package com.talibansari0104.HospitalManagementSystem.controller;

import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentWIthHod;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.AddDoctorDto;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDto;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDtoWithDetail;
import com.talibansari0104.HospitalManagementSystem.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@RestController
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping("/doctor")
    public ResponseEntity<DoctorDto> addDoctor(@RequestBody AddDoctorDto addDoctorDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.addDoctor(addDoctorDto));
    }

    @GetMapping("/doctor/{doctor_id}")
    public ResponseEntity<DoctorDto> getDoctorById(@PathVariable("doctor_id") Long id){
        return ResponseEntity.ok(doctorService.findDoctorById(id));
    }

    @GetMapping("/doctor")
    public ResponseEntity<List<DoctorDto>> getAllDoctor(){
        return ResponseEntity.ok(doctorService.getAllDoctor());
    }

    @DeleteMapping("/doctor/{doctor_id}")
    public ResponseEntity<Void> deleteDoctorById(@PathVariable("doctor_id") Long id){
        doctorService.DeleteDoctorById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/doctor/{doctor_id}")
    public ResponseEntity<DoctorDto> updateDoctor(@PathVariable("doctor_id") Long id, @RequestBody Map<String, Object> updates){
     return ResponseEntity.ok(doctorService.updateDoctorById(id, updates));
    }

    @GetMapping("/doctorDetails/{doctor_id}")
    public ResponseEntity<DoctorDtoWithDetail> getDoctorWithDetail(@PathVariable("doctor_id") Long id){
        return ResponseEntity.ok(doctorService.findDoctorWithDetailById(id));
    }

    @GetMapping("/doctor/{doctor_id}/departments")
    public ResponseEntity<Set<DepartmentWIthHod>> getDepartmentsWithHod(@PathVariable("doctor_id") Long id){
        return ResponseEntity.ok(doctorService.getDepartmentsByDoctorId(id));
    }
}
