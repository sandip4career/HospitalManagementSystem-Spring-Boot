package com.hospital.HospitalManagementSystem.Service;
import com.hospital.HospitalManagementSystem.models.Bill;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(BillService.class);

    public List<Bill> getAllBill(){
        try {
            System.out.println("into service layer");
            return null;
        }catch (Exception e){
            logger.error("An error occurred while fetching all Bills: {}",e.getMessage(),e);
            return null;
        }
    }

    public Bill getBillById(Long id){
        try {
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while fetching bill with Id{} : {}",id,e.getMessage(),e);
            return null;
        }
    }


    public Bill createBill(Bill bill){
        try {
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while Creating bill: {}",e.getMessage(),e);
            return null;
        }
    }

    public  void deleteBill(Long id){
        try {

        } catch (Exception e) {
            logger.error("An error occurred while deleting doctor with Id{} : {}",id,e.getMessage(),e);

        }
    }

    public Bill updateBill(Long id){
        try {
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while updating doctor with Id{} : {}",id,e.getMessage(),e);
            return null;
        }
    }
}
