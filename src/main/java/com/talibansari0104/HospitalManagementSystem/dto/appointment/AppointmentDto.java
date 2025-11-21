package com.talibansari0104.HospitalManagementSystem.dto.appointment;

import com.talibansari0104.HospitalManagementSystem.entity.Doctor;
import com.talibansari0104.HospitalManagementSystem.entity.Patient;
import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AppointmentDto {
    private Long id;
    private String reason;
    private String status;
    private LocalDateTime appointmentTime;
    private Patient patient;
    private Doctor doctor;
}
