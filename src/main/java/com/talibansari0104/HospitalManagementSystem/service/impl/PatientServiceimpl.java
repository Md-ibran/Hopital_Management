package com.talibansari0104.HospitalManagementSystem.service.impl;

import com.talibansari0104.HospitalManagementSystem.dto.patient.AddPatientDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.PatientDto;
import com.talibansari0104.HospitalManagementSystem.dto.patient.PatientDtoWithAllDetail;
import com.talibansari0104.HospitalManagementSystem.entity.Appointment;
import com.talibansari0104.HospitalManagementSystem.entity.Insurance;
import com.talibansari0104.HospitalManagementSystem.entity.Patient;
import com.talibansari0104.HospitalManagementSystem.entity.type.BloodGroupType;
import com.talibansari0104.HospitalManagementSystem.repository.PatientRepository;
import com.talibansari0104.HospitalManagementSystem.service.PatientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class PatientServiceimpl implements PatientService {
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;
    @Override
    public PatientDto registerPatient(AddPatientDto addPatientDto) {
        Patient patient = new Patient();
        modelMapper.map(addPatientDto, patient);
        Patient newPatient = patientRepository.save(patient);
        return modelMapper.map(newPatient, PatientDto.class);

    }

    @Override
    public PatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient is not available with this id"));
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public void deletePatientById(Long id) {
        if(!patientRepository.existsById(id)) throw new IllegalArgumentException("Patient not available with this id");
        patientRepository.deleteById(id);
    }

    @Override
    public List<PatientDto> getAllPatient() {
        List<Patient> patients = patientRepository.findAll();
       return patients.stream().map((patient -> modelMapper.map(patient, PatientDto.class))).toList();
    }

    @Override
    @Transactional
    public PatientDtoWithAllDetail getPatientDetail(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient not present with this id"));
        List<Appointment> appointments = patient.getAppointments();
        Insurance insurance = patient.getInsurance();
        PatientDtoWithAllDetail pd = new PatientDtoWithAllDetail();
        modelMapper.map(patient, pd);
        pd.setAppointments(appointments);
        pd.setInsurance(insurance);
        return pd;

    }

    @Override
    public PatientDto updatePatientById(Long id, Map<String, Object> updates) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("no found!!!"));
        updates.forEach((key, value) -> {
            switch (key) {
                case "name" : patient.setName((String) value);
                break;
                case "email" : patient.setEmail((String) value);
                break;
                case "birthDate" : patient.setBirthDate(LocalDate.parse((String) value));
                break;
                case "bloodGroup" : patient.setBloodGroup(BloodGroupType.valueOf((String)value));
                break;
                default:throw new IllegalArgumentException("at-least a field is required to update the value");
            }
        });
        patientRepository.save(patient);
        return modelMapper.map(patient, PatientDto.class);
    }

}




