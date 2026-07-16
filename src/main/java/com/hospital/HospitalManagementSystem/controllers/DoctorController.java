package com.hospital.HospitalManagementSystem.controllers;

import com.hospital.HospitalManagementSystem.Service.DoctorService;
import com.hospital.HospitalManagementSystem.models.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public Page<Doctor> getAllDoctors(@RequestParam(defaultValue = "0")int page,
                                        @RequestParam(defaultValue = "2")int size){
        System.out.println("Fetching the doctors");
        return doctorService.getAllDoctors(page,size);

    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor){
        System.out.println("Creating doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getPatientById(@PathVariable Long id){
        System.out.println("Fetching ID by DoctorID");
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
        doctorService.deleteDoctor(id);
        System.out.println("Doctor was successfully deleted!!");
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id,@RequestBody Doctor doctor){
        System.out.println("Updating doctor with ID"+id);
        return doctorService.updateDoctor(id, doctor);

    }
}
