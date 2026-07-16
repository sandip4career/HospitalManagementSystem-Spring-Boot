package com.hospital.HospitalManagementSystem.Service;

import com.hospital.HospitalManagementSystem.models.Appointment;
import com.hospital.HospitalManagementSystem.repository.AppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Page<Appointment> getAllAppointment(int page, int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            return appointmentRepository.findAll(pageable);
        } catch (Exception e) {
            logger.error("An error occurred while fetching all appointments: {}", e.getMessage(), e);
            return Page.empty();
        }
    }

    public Appointment getAppointmentById(Long id) {
        try {
            return appointmentRepository.findById(id).orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching appointment with Id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }

    public Appointment createAppointment(Appointment appointment) {
        try {
            return appointmentRepository.save(appointment);
        } catch (Exception e) {
            logger.error("An error occurred while creating appointment: {}", e.getMessage(), e);
            return null;
        }
    }

    public void deleteAppointment(Long id) {
        try {
            appointmentRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("An error occurred while deleting appointment with Id {}: {}", id, e.getMessage(), e);
        }
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {
        try {
            appointment.setId(id);
            return appointmentRepository.save(appointment);
        } catch (Exception e) {
            logger.error("An error occurred while updating appointment with Id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }

}
