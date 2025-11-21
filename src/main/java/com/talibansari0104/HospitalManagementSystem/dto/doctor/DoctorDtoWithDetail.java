package com.talibansari0104.HospitalManagementSystem.dto.doctor;
import com.talibansari0104.HospitalManagementSystem.entity.Appointment;
import com.talibansari0104.HospitalManagementSystem.entity.Department;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DoctorDtoWithDetail {
    private Long id;
    private String name;
    private String email;
    private String specialization;
    private LocalDateTime createAt;
    private List<Appointment> appointments;
    private Department headOf;
    private Set<Department> departments = new HashSet<>();
}
