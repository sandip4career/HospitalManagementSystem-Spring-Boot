package com.hospital.HospitalManagementSystem.repository;

import com.hospital.HospitalManagementSystem.models.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}

