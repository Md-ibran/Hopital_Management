package com.talibansari0104.HospitalManagementSystem.controller;

import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.AddPatientDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.PatientDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.PatientDtoWithAllDetail;
import com.talibansari0104.HospitalManagementSystem.entity.Appointment;
import com.talibansari0104.HospitalManagementSystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping("/patient")
    public ResponseEntity<PatientDto> addPatient(@RequestBody AddPatientDto addPatientDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.registerPatient(addPatientDto));
    }

    @GetMapping("/patient/{patient_id}")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable("patient_id") Long id){
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @DeleteMapping("/patient/{patient_id}")
    public ResponseEntity<Void> deletePatientById(@PathVariable("patient_id") Long id){
        patientService.deletePatientById(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/patient")
    public  ResponseEntity<List<PatientDto>> getAllPatient(){
        List<PatientDto> allPatient = patientService.getAllPatient();
        return  ResponseEntity.ok(allPatient);
    }

    @GetMapping("/patientDetail/{patient_id}")
    public ResponseEntity<PatientDtoWithAllDetail> getPatientDetailWithId(@PathVariable("patient_id") Long id){
        PatientDtoWithAllDetail patientDetail = patientService.getPatientDetail(id);
        return ResponseEntity.ok(patientDetail);
    }

    @PutMapping("/patient/{patient_id}")
    public  ResponseEntity<PatientDto> editPatient( @PathVariable("patient_id") Long id, @RequestBody Map<String, Object> updates){
        PatientDto patientDto = patientService.updatePatientById(id, updates);
        return ResponseEntity.ok(patientDto);
    }







}
