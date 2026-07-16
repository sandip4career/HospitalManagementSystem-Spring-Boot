package com.hospital.HospitalManagementSystem.controllers;

import com.hospital.HospitalManagementSystem.Service.PatientService;
import com.hospital.HospitalManagementSystem.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @GetMapping
    public Page<Patient> getAllPatients(@RequestParam(defaultValue = "0")int page,
                                        @RequestParam(defaultValue = "2")int size){
        System.out.println("Fetching the patients");
        return patientService.getAllPatient(page,size);

    }

    @PostMapping
    public Patient createPatient(@RequestBody Patient patient){
        System.out.println("Creating patient");
        return patientService.createPatient(patient);
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){
        System.out.println("Fetching ID by PatientID");
        return patientService.getPatientById(id);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
        patientService.deletePatient(id);
        System.out.println("User was successfully deleted!!");
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id,@RequestBody Patient patient){
        System.out.println("Updating patient with ID"+id);
        return patientService.updatePatient(id, patient);

    }
}
