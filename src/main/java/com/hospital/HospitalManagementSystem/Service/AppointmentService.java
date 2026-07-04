package com.hospital.HospitalManagementSystem.Service;
import com.hospital.HospitalManagementSystem.models.Appointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    public List<Appointment> getAllAppointment(){
        try {
            System.out.println("into service layer");
            return null;
        }catch (Exception e){
            logger.error("An error occurred while fetching all appointment: {}",e.getMessage(),e);
            return null;
        }
    }

    public Appointment getAppointmentById(Long id){
        try {
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while fetching appointment with Id{} : {}",id,e.getMessage(),e);
            return null;
        }
    }


    public Appointment createAppointment(Appointment appointment){
        try {
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while Creating appointment: {}",e.getMessage(),e);
            return null;
        }
    }

    public  void deleteAppointment(Long id){
        try {

        } catch (Exception e) {
            logger.error("An error occurred while deleting doctor with Id{} : {}",id,e.getMessage(),e);

        }
    }

    public Appointment updateAppointment(Long id){
        try {
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while updating doctor with Id{} : {}",id,e.getMessage(),e);
            return null;
        }
    }
}
