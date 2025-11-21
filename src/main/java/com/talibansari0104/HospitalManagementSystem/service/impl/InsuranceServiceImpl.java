package com.talibansari0104.HospitalManagementSystem.service.impl;

import com.talibansari0104.HospitalManagementSystem.dto.insurance.AddInsuranceDto;
import com.talibansari0104.HospitalManagementSystem.dto.insurance.InsuranceDto;
import com.talibansari0104.HospitalManagementSystem.entity.Insurance;
import com.talibansari0104.HospitalManagementSystem.entity.Patient;
import com.talibansari0104.HospitalManagementSystem.repository.InsuranceRepository;
import com.talibansari0104.HospitalManagementSystem.repository.PatientRepository;
import com.talibansari0104.HospitalManagementSystem.service.InsuranceService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class InsuranceServiceImpl implements InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public InsuranceDto createInsurance(Long id, AddInsuranceDto addInsuranceDto) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("patient not found with this id..?"));
        Insurance insurance = new Insurance();
        modelMapper.map(addInsuranceDto, insurance);
        insurance.setPatient(patient);
        patient.setInsurance(insurance);
        patientRepository.save(patient);
        Insurance savedInsurance = patient.getInsurance();
        return modelMapper.map(savedInsurance, InsuranceDto.class);
    }

    @Override
    public List<InsuranceDto> getAllInsurances() {
        List<Insurance> insurances = insuranceRepository.findAll();
        return insurances.stream().map((insurance -> modelMapper.map(insurance, InsuranceDto.class))).toList();
    }

    @Override
    public InsuranceDto findByPatientId(Long id) {
        Insurance insurance = insuranceRepository.findInsuranceByPatientId(id).orElseThrow(()->new IllegalArgumentException("this patient do not have this insurance with id " +  id));
        return modelMapper.map(insurance, InsuranceDto.class);

    }

    @Override
    public void deleteById(Long id) {
        if (!insuranceRepository.existsById(id)) throw new IllegalArgumentException("insurance not exist with this id  " + id);
        insuranceRepository.deleteById(id);
    }

    @Override
    public InsuranceDto updateById(Long id, Map<String, Object> updates) {
        Insurance insurance = insuranceRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("insurance not found with this id"));
        Set<Map.Entry<String, Object>> entries = updates.entrySet();
        for (Map.Entry<String, Object> entry : entries){
            switch (entry.getKey()) {
                case "policyNumber": insurance.setPolicyNumber((String) entry.getValue());
                break;
                case "provider" : insurance.setProvider((String) entry.getValue());
                break;
                case "validUntil" : insurance.setValidUntil(LocalDate.parse((String) entry.getValue()));
                break;
                default: throw new IllegalArgumentException("at-least a field is required to update the value");
            }
        }
        insuranceRepository.save(insurance);
        return modelMapper.map(insurance, InsuranceDto.class);
    }
}
