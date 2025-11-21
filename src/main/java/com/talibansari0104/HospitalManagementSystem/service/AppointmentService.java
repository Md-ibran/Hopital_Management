package com.talibansari0104.HospitalManagementSystem.service;

import com.talibansari0104.HospitalManagementSystem.dto.appointment.AddAppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDtoWithoutDetail;

import java.util.List;

public interface AppointmentService {
    AppointmentDto createAppointment(Long patientId, Long doctorId, AddAppointmentDto addAppointmentDto);

    AppointmentDto getAppointmentById(Long id);

    List<AppointmentDtoWithoutDetail> findAllAppointment();

    void deleteAppointmentById(Long id);

    AppointmentDto updateAppointmentById(Long appointmentId, Long doctorId);

    List<AppointmentDto> getAppointmentByPatientId(Long id);


    List<AppointmentDto> getAppointmentByDoctorId(Long id);
}

