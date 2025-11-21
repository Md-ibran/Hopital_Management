package com.talibansari0104.HospitalManagementSystem.repository;

import com.talibansari0104.HospitalManagementSystem.entity.Insurance;
import com.talibansari0104.HospitalManagementSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PatientRepository extends JpaRepository<Patient, Long> {

}
