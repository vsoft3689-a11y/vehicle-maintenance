package com.vehicle.maintenance.service;

import com.vehicle.maintenance.model.Maintenance;
import com.vehicle.maintenance.repository.MaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MaintenanceService {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    // ✅ Get all maintenance records (for Admin)
    public List<Maintenance> getAllMaintenanceRecords() {
        return maintenanceRepository.findAll();
    }

    // ✅ Get maintenance by vehicle ID
    public List<Maintenance> getMaintenanceByVehicle(Long vehicleId) {
        return maintenanceRepository.findByVehicleId(vehicleId);
    }

    // ✅ Get maintenance by user ID
    public List<Maintenance> getMaintenanceByUser(Long userId) {
        return maintenanceRepository.findByUserId(userId);
    }

    // ✅ Save new maintenance booking (User Booking)
    public Maintenance saveMaintenance(Maintenance maintenance) {
        if (maintenance.getCost() == null) {
            maintenance.setCost(0.0);
        }

        if (maintenance.getStatus() == null || maintenance.getStatus().trim().isEmpty()) {
            maintenance.setStatus("Pending");
        }

        if (maintenance.getServiceType() == null || maintenance.getServiceType().trim().isEmpty()) {
            maintenance.setServiceType("General Checkup");
        }

        if (maintenance.getServiceDate() == null) {
            maintenance.setServiceDate(LocalDate.now());
        }

        maintenance.setUserConfirmed(false); // default false for new requests

        return maintenanceRepository.save(maintenance);
    }

    // ✅ Update maintenance status or cost (Admin Panel)
    public Maintenance updateStatus(Long id, String status, Double cost) {
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance record not found with ID: " + id));

        if (status != null && !status.trim().isEmpty()) {
            maintenance.setStatus(status);
        }

        if (cost != null) {
            maintenance.setCost(cost);
        }

        return maintenanceRepository.save(maintenance);
    }

    // ✅ User confirms repair (User Dashboard)
    public Maintenance confirmRepair(Long id) {
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));
        maintenance.setUserConfirmed(true);
        maintenance.setStatus("Approved");
        return maintenanceRepository.save(maintenance);
    }

    // ✅ Delete maintenance record (optional)
    public void deleteMaintenance(Long id) {
        if (maintenanceRepository.existsById(id)) {
            maintenanceRepository.deleteById(id);
        } else {
            throw new RuntimeException("Maintenance record not found with ID: " + id);
        }
    }
}
