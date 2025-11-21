package com.talibansari0104.HospitalManagementSystem.dto.department;

import com.talibansari0104.HospitalManagementSystem.entity.Doctor;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentWIthHod {
    private Long id;
    private String name;
    private Doctor headDoctor;
}
