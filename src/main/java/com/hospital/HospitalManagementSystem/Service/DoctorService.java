package com.hospital.HospitalManagementSystem.Service;

import com.hospital.HospitalManagementSystem.models.Doctor;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private DoctorRepository doctorRepository;

    // GET ALL DOCTORS
    public List<Doctor> getAllDoctors() {
        try {
            System.out.println("into doctor service layer");
            return doctorRepository.findAll();
        } catch (Exception e) {
            logger.error("An error occurred while fetching all doctors: {}", e.getMessage(), e);
            return null;
        }
    }

    // GET DOCTOR BY ID
    public Doctor getDoctorById(Long id) {
        try {
            Optional<Doctor> doctor = doctorRepository.findById(id);
            return doctor.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching doctor with id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }

    // CREATE DOCTOR
    public Doctor createDoctor(Doctor doctor) {
        try {
            doctorRepository.save(doctor);
            return doctor;
        } catch (Exception e) {
            logger.error("An error occurred while creating doctor: {}", e.getMessage(), e);
            return null;
        }
    }

    // DELETE DOCTOR
    public void deleteDoctor(Long id) {
        try {
            logger.info("Deleting doctor with id: {}", id);
            doctorRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("An error occurred while deleting doctor with id {}: {}", id, e.getMessage(), e);
        }
    }

    // UPDATE DOCTOR
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        try {
            Optional<Doctor> existingDoctor = doctorRepository.findById(id);

            if (existingDoctor.isPresent()) {
                Doctor d = existingDoctor.get();

                d.setName(updatedDoctor.getName());
                d.setSpeciality(updatedDoctor.getSpeciality());

                doctorRepository.save(d);

                return d;
            } else {
                logger.error("Doctor with ID {} not found", id);
                return null;
            }

        } catch (Exception e) {
            logger.error("An error occurred while updating doctor with id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }
}