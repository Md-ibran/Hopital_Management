package com.talibansari0104.HospitalManagementSystem.controller;


import com.talibansari0104.HospitalManagementSystem.dto.appointment.AddAppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDto;
import com.talibansari0104.HospitalManagementSystem.dto.appointment.AppointmentDtoWithoutDetail;
import com.talibansari0104.HospitalManagementSystem.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AppointmentController {

     private final AppointmentService appointmentService;

     @PostMapping("/appointment/{patient_id}/{doctor_id}")
     public ResponseEntity<AppointmentDto> createAppointment(@PathVariable("patient_id") Long patientId, @PathVariable("doctor_id") Long doctorId, @RequestBody AddAppointmentDto addAppointmentDto){
         AppointmentDto appointment = appointmentService.createAppointment(patientId, doctorId, addAppointmentDto);
         return new ResponseEntity<>(appointment, HttpStatus.CREATED);
     }
     @GetMapping("/appointment/{appointment_id}")
     public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable("appointment_id")  Long id){
         return ResponseEntity.ok(appointmentService.getAppointmentById(id));
     }

     @GetMapping("/appointment")
     public ResponseEntity<List<AppointmentDtoWithoutDetail>>  getAllAppointment(){
         return ResponseEntity.ok(appointmentService.findAllAppointment());
     }


     @DeleteMapping("/appointment/{appointment_id}")
     public ResponseEntity<Void> deleteAppointmentById(@PathVariable("appointment_id") Long id){
         appointmentService.deleteAppointmentById(id);
         return ResponseEntity.noContent().build();
     }
     @PatchMapping("/appointment/{appointment_id}/{doctor_id}")
     public ResponseEntity<AppointmentDto> assignAppointmentToAnotherDoctor(@PathVariable Long appointment_id, @PathVariable Long doctor_id){
        return ResponseEntity.ok(appointmentService.updateAppointmentById(appointment_id, doctor_id));
     }

    @GetMapping("/appointment/patient/{patient_id}")
    public ResponseEntity<List<AppointmentDto>> getAppointmentByPatientId(@PathVariable("patient_id") Long id){
         return ResponseEntity.ok(appointmentService.getAppointmentByPatientId(id));
    }

    @GetMapping("/appointment/doctor/{doctor_id}")
    public ResponseEntity<List<AppointmentDto>> getAppointmentByDoctorId(@PathVariable("doctor_id") Long id){
         return ResponseEntity.ok(appointmentService.getAppointmentByDoctorId(id));
    }



}
