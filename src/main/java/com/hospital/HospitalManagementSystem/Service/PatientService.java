package com.hospital.HospitalManagementSystem.Service;

import com.hospital.HospitalManagementSystem.models.Patient;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatient(){
        try {
            System.out.println("into service layer");
            return patientRepository.findAll();
        }catch (Exception e){
            System.out.println("Error Message:"+ e.getMessage());
            logger.error("An error occurred while fetching all patients: {}",e.getMessage(),e);
            return null;
        }
    }



    public Patient getPatientById(Long id) {
        try {
            Optional<Patient> patient = patientRepository.findById(id);
            return patient.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching patient with id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }


    public  Patient createPatient(Patient patient){
        try {
            patientRepository.save(patient);
            return patient;
        } catch (Exception e) {
            logger.error("An error occurred while Creating patient: {}",e.getMessage(),e);
            return null;
        }
    }

    public  void deletePatient(Long id){
        try {
            logger.info("Deleting patient with id: {}",id);
            patientRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("An error occurred while deleting patient with Id{} : {}",id,e.getMessage(),e);

        }
    }

    public Patient updatePatient(Long id, Patient updatedpatient){
        try {
              Optional<Patient> existingPatient = patientRepository.findById(id);
              if (existingPatient.isPresent()){
                  Patient p = existingPatient.get();
                  p.setName(updatedpatient.getName());
                  p.setAge(updatedpatient.getAge());
                  p.setGender(updatedpatient.getGender());
                  patientRepository.save(p);

                  return updatedpatient;

              }else {
                  logger.error("Patient with ID {} not found",id);
                  return null;
              }
        } catch (Exception e) {
            logger.error("An error occurred while updating patient with Id{} : {}",id,e.getMessage(),e);

            return null;
        }
    }
}



