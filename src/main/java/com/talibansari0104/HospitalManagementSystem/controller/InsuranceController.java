package com.talibansari0104.HospitalManagementSystem.controller;
import com.talibansari0104.HospitalManagementSystem.dto.insurance.AddInsuranceDto;
import com.talibansari0104.HospitalManagementSystem.dto.insurance.InsuranceDto;
import com.talibansari0104.HospitalManagementSystem.service.InsuranceService;
import com.talibansari0104.HospitalManagementSystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class InsuranceController {
    private final InsuranceService insuranceService;
    private final PatientService patientService;


    @PostMapping("/insurance/{patient_id}")
    public ResponseEntity<InsuranceDto> createInsuranceForPatient(@PathVariable("patient_id") Long id, @RequestBody AddInsuranceDto addInsuranceDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(insuranceService.createInsurance(id, addInsuranceDto));
    }

    @GetMapping("/insurance")
    public ResponseEntity<List<InsuranceDto>> getAllInsurance(){
        return ResponseEntity.ok(insuranceService.getAllInsurances());
    }
    @GetMapping("/insurance/{patient_id}")
    public ResponseEntity<InsuranceDto> getInsuranceByPatientId(@PathVariable("patient_id") Long id){
        return ResponseEntity.ok(insuranceService.findByPatientId(id));
    }


    @DeleteMapping("/insurance/{insurance_id}")
    public ResponseEntity<Void> deletePatientById(@PathVariable("insurance_id") Long id){
        insuranceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/insurance/{insurance_id}")
    public ResponseEntity<InsuranceDto> updateById(@PathVariable("insurance_id") Long id, @RequestBody Map<String, Object> updates){
        return ResponseEntity.ok(insuranceService.updateById(id, updates));
    }
}
