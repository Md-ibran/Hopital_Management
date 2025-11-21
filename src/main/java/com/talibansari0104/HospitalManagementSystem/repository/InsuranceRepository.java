package com.talibansari0104.HospitalManagementSystem.repository;

import com.talibansari0104.HospitalManagementSystem.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
    @Query(value = "select * from insurance  where patient_id = :id", nativeQuery = true)
    Optional<Insurance> findInsuranceByPatientId(@Param("id") Long id);
}
