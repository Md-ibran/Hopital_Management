package com.talibansari0104.HospitalManagementSystem.repository;

import com.talibansari0104.HospitalManagementSystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment, Long> {
    @Query(value = "select * from appointment where patient_id=:patientId", nativeQuery = true)
    List<Appointment> findByPatientId(@Param("patientId") Long id);


    @Query(value = "select * from appointment where doctor_id=:doctorId", nativeQuery = true)
    List<Appointment> findByDoctorId(@Param("doctorId") Long id);
}
