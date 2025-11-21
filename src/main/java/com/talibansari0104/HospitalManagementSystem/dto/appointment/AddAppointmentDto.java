package com.talibansari0104.HospitalManagementSystem.dto.appointment;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AddAppointmentDto {
    private String reason;
    private String status;
    private LocalDateTime appointmentTime;
}
