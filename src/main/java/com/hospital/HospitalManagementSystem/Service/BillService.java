package com.hospital.HospitalManagementSystem.Service;

import com.hospital.HospitalManagementSystem.models.Bill;
import com.hospital.HospitalManagementSystem.repository.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(BillService.class);

    @Autowired
    private BillRepository billRepository;

    public Page<Bill> getAllBills(int page, int size) {
        try {
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page, size);
            return billRepository.findAll(pageable);
        } catch (Exception e) {
            logger.error("An error occurred while fetching all bills: {}", e.getMessage(), e);
            return null;
        }
    }

    public Bill getBillById(Long id) {
        try {
            Optional<Bill> bill = billRepository.findById(id);
            return bill.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching bill with id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }

    public Bill createBill(Bill bill) {
        try {
            return billRepository.save(bill);
        } catch (Exception e) {
            logger.error("An error occurred while creating bill: {}", e.getMessage(), e);
            return null;
        }
    }

    public void deleteBill(Long id) {
        try {
            logger.info("Deleting bill with id: {}", id);
            billRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("An error occurred while deleting bill with id {}: {}", id, e.getMessage(), e);
        }
    }

    public Bill updateBill(Long id, Bill updatedBill) {
        try {
            Optional<Bill> existingBill = billRepository.findById(id);

            if (existingBill.isPresent()) {
                Bill b = existingBill.get();

                // Update fields according to your Bill model
                b.setAmount(updatedBill.getAmount());

                billRepository.save(b);
                return b;
            } else {
                logger.error("Bill with ID {} not found", id);
                return null;
            }

        } catch (Exception e) {
            logger.error("An error occurred while updating bill with id {}: {}", id, e.getMessage(), e);
            return null;
        }
    }
}

