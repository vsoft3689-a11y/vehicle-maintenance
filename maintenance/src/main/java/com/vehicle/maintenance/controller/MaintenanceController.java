package com.vehicle.maintenance.controller;

import com.vehicle.maintenance.model.Maintenance;
import com.vehicle.maintenance.model.User;
import com.vehicle.maintenance.model.Vehicle;
import com.vehicle.maintenance.model.AssignedPaperRequest;
import com.vehicle.maintenance.repository.UserRepository;
import com.vehicle.maintenance.repository.VehicleRepository;
import com.vehicle.maintenance.repository.MaintenanceRepository;
import com.vehicle.maintenance.service.MaintenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/maintenance")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "http://localhost:3002"
})
public class MaintenanceController {

    @Autowired
    private MaintenanceService maintenanceService;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    // ✅ 1. User books new maintenance
    @PostMapping("/book")
    public ResponseEntity<?> bookService(@RequestBody Maintenance maintenance) {
        try {
            if (maintenance.getVehicle() == null || maintenance.getVehicle().getId() == null)
                return ResponseEntity.badRequest().body("Vehicle ID missing!");

            if (maintenance.getUser() == null || maintenance.getUser().getId() == null)
                return ResponseEntity.badRequest().body("User ID missing!");

            Vehicle vehicle = vehicleRepository.findById(maintenance.getVehicle().getId())
                    .orElseThrow(() -> new RuntimeException("Vehicle not found"));
            User user = userRepository.findById(maintenance.getUser().getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            maintenance.setVehicle(vehicle);
            maintenance.setUser(user);
            maintenance.setStatus("Pending");
            maintenance.setCost(0.0);
            maintenance.setRepairDetails(null);

            Maintenance saved = maintenanceService.saveMaintenance(maintenance);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to book service: " + e.getMessage());
        }
    }

    // ✅ 2. Admin: Get all maintenance
    @GetMapping("/all")
    public List<Maintenance> getAllMaintenance() {
        return maintenanceService.getAllMaintenanceRecords();
    }

    // ✅ 3. User: Get maintenance by user
    @GetMapping("/user/{userId}")
    public List<Maintenance> getByUser(@PathVariable Long userId) {
        return maintenanceService.getMaintenanceByUser(userId);
    }

    // ✅ 4. Optional: Get maintenance by vehicle
    @GetMapping("/vehicle/{vehicleId}")
    public List<Maintenance> getByVehicle(@PathVariable Long vehicleId) {
        return maintenanceService.getMaintenanceByVehicle(vehicleId);
    }

    // ✅ 5. Get single maintenance record
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Maintenance> optional = maintenanceRepository.findById(id);
        return optional.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ 6. Admin updates status or cost (combined)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStatusOrCost(@PathVariable Long id, @RequestBody Map<String, Object> req) {
        try {
            String newStatus = req.containsKey("status") ? req.get("status").toString() : null;
            Double cost = req.containsKey("cost") ? Double.parseDouble(req.get("cost").toString()) : null;

            Maintenance updated = maintenanceService.updateStatus(id, newStatus, cost);
            return ResponseEntity.ok(updated);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to update maintenance: " + e.getMessage());
        }
    }

    // ✅ 7. Admin sets cost separately
    @PutMapping("/{id}/cost")
    public ResponseEntity<?> updateCost(@PathVariable Long id, @RequestBody Map<String, Object> req) {
        try {
            if (!req.containsKey("cost"))
                return ResponseEntity.badRequest().body("Missing 'cost' field!");

            double cost = Double.parseDouble(req.get("cost").toString());
            Maintenance maintenance = maintenanceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Maintenance not found"));

            maintenance.setCost(cost);
            maintenance.setStatus("Waiting for User Confirmation");
            maintenanceRepository.save(maintenance);

            return ResponseEntity.ok(maintenance);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to set cost: " + e.getMessage());
        }
    }

    // ✅ 8. User confirms/rejects cost
    @PutMapping("/{id}/confirm")
    public ResponseEntity<?> confirmCost(@PathVariable Long id, @RequestBody Map<String, Object> req) {
        try {
            String decision = (String) req.get("decision");
            Maintenance m = maintenanceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Maintenance not found"));

            if ("accept".equalsIgnoreCase(decision)) {
                m.setStatus("Approved by User");
                m.setUserConfirmed(true);
            } else if ("reject".equalsIgnoreCase(decision)) {
                m.setStatus("Rejected by User");
                m.setUserConfirmed(false);
            } else {
                return ResponseEntity.badRequest().body("Invalid decision! Must be 'accept' or 'reject'.");
            }

            maintenanceRepository.save(m);
            return ResponseEntity.ok(m);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to confirm cost: " + e.getMessage());
        }
    }

    // ✅ 9. Admin adds repair details dynamically
    @PutMapping("/{id}/repair-details")
    public ResponseEntity<?> updateRepairDetails(@PathVariable Long id, @RequestBody Map<String, Object> req) {
        try {
            if (!req.containsKey("repairDetails"))
                return ResponseEntity.badRequest().body("Missing 'repairDetails' field!");

            String details = req.get("repairDetails").toString();
            Maintenance maintenance = maintenanceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Maintenance not found"));

            maintenance.setRepairDetails(details);
            maintenanceRepository.save(maintenance);

            return ResponseEntity.ok(maintenance);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to update repair details: " + e.getMessage());
        }
    }

    // ✅ 10. Get repair details for user view
    @GetMapping("/{id}/repair-details")
    public ResponseEntity<?> getRepairDetails(@PathVariable Long id) {
        try {
            Maintenance maintenance = maintenanceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Maintenance not found"));
            String details = maintenance.getRepairDetails();
            if (details == null || details.isEmpty())
                details = "No repair details added yet.";
            return ResponseEntity.ok(Map.of("repairDetails", details));

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Failed to fetch repair details: " + e.getMessage());
        }
    }

    // ✅ 11. Delete maintenance record
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMaintenance(@PathVariable Long id) {
        try {
            maintenanceService.deleteMaintenance(id);
            return ResponseEntity.ok("Maintenance record deleted successfully!");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to delete: " + e.getMessage());
        }
    }

    // 🧩 Optional: Reminder feature
    @GetMapping("/reminders")
    public ResponseEntity<?> getReminders() {
        List<String> reminders = List.of(
                "Oil change due next week",
                "Brake inspection pending for Vehicle ID 5"
        );
        return ResponseEntity.ok(reminders);
    }

    // ✅ 12. Admin sends assigned paper/report to user
    @PostMapping("/assigned-paper/send")
    public ResponseEntity<String> sendReportToUser(@RequestBody AssignedPaperRequest req) {
        try {
            // Placeholder for logic to save info or send email to user
            return ResponseEntity.ok("Report sent successfully to user ID " + req.getUserId());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to send report: " + e.getMessage());
        }
    }

    // ✅ 13. Generate detailed service report for PDF (NEW)
    @GetMapping("/report/{reportId}")
    public ResponseEntity<Map<String, Object>> getDetailedReport(@PathVariable Long reportId) {
        Maintenance booking = maintenanceRepository.findById(reportId).orElse(null);
        if (booking == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> report = new HashMap<>();
        report.put("reportId", booking.getId());
        report.put("customerName", booking.getUser().getName());
        report.put("vehicleNumber", booking.getVehicle().getVehicleNumber());
        report.put("serviceType", booking.getServiceType());
        report.put("serviceDate", booking.getServiceDate());
        report.put("cost", booking.getCost());
        report.put("status", booking.getStatus());
        report.put("remarks", booking.getRemarks());
        report.put("replacedParts", booking.getRepairDetails());

        return ResponseEntity.ok(report);
    }



}
