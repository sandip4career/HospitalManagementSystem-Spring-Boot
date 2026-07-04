package com.hospital.HospitalManagementSystem.controllers;

import com.hospital.HospitalManagementSystem.models.Doctor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    @GetMapping
    public List<Doctor> getAllDoctors(){
        System.out.println("Fetching the Doctor");
        return null;
    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor){
        System.out.println("Creating Doctor");
        return doctor;
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        System.out.println("Fetching ID by DoctorID");
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){

    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id){

    }
}
