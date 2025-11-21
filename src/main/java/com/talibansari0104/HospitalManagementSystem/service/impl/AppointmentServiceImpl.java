package com.talibansari0104.HospitalManagementSystem.service.impl;

import com.talibansari0104.HospitalManagementSystem.dto.appointment.AddAppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDtoWithoutDetail;
import com.talibansari0104.HospitalManagementSystem.entity.Appointment;
import com.talibansari0104.HospitalManagementSystem.entity.Doctor;
import com.talibansari0104.HospitalManagementSystem.entity.Patient;
import com.talibansari0104.HospitalManagementSystem.repository.AppointmentRepo;
import com.talibansari0104.HospitalManagementSystem.repository.DoctorRepository;
import com.talibansari0104.HospitalManagementSystem.repository.PatientRepository;
import com.talibansari0104.HospitalManagementSystem.service.AppointmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepo appointmentRepo;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    @Override
    public AppointmentDto createAppointment(Long patientId, Long doctorId, AddAppointmentDto addAppointmentDto) {
        Appointment appointment = new Appointment();
        modelMapper.map(addAppointmentDto, appointment);
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        Appointment savedAppointment = appointmentRepo.save(appointment);
        return modelMapper.map(savedAppointment, AppointmentDto.class);
    }

    @Override
    public AppointmentDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepo.findById(id).orElseThrow();
        return modelMapper.map(appointment, AppointmentDto.class);
    }

    @Override
    public List<AppointmentDtoWithoutDetail> findAllAppointment() {
        List<Appointment> appointments = appointmentRepo.findAll();
       return appointments.stream().map(appointment -> modelMapper.map(appointment, AppointmentDtoWithoutDetail.class)).toList();
    }

    @Override
    public void deleteAppointmentById(Long id) {
       if (!appointmentRepo.existsById(id)) throw new IllegalArgumentException("not found!");
       appointmentRepo.deleteById(id);
    }

    @Override
    @Transactional
    public AppointmentDto updateAppointmentById(Long appointmentId, Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow();
        appointment.setDoctor(doctor);
        Appointment save = appointmentRepo.save(appointment);
        return modelMapper.map(save, AppointmentDto.class);
    }

    @Override
    public List<AppointmentDto> getAppointmentByPatientId(Long id) {
        List<Appointment> appointments = appointmentRepo.findByPatientId(id);
       return appointments.stream().map(appointment -> modelMapper.map(appointment, AppointmentDto.class)).toList();
    }

    @Override
    public List<AppointmentDto> getAppointmentByDoctorId(Long id) {
        List<Appointment> appointments = appointmentRepo.findByDoctorId(id);
       return appointments.stream().map(appointment->modelMapper.map(appointment, AppointmentDto.class)).toList();
    }


}
