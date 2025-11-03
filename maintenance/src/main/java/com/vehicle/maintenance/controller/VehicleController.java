package com.vehicle.maintenance.controller;

import com.vehicle.maintenance.model.Vehicle;
import com.vehicle.maintenance.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(
        origins = {
                "http://localhost:3002",
                "http://127.0.0.1:3002",
                "http://localhost:5500"
        },
        allowCredentials = "true"
)
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // ✅ 1. Add vehicle for a specific user
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        if (vehicle.getUser() == null || vehicle.getUser().getId() == null) {
            throw new RuntimeException("User ID is required");
        }
        return vehicleService.addVehicle(vehicle.getUser().getId(), vehicle);
    }

    // ✅ 2. Get all vehicles (Admin view)
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // ✅ 3. Get vehicles by user (User view)
    @GetMapping("/user/{userId}")
    public List<Vehicle> getUserVehicles(@PathVariable Long userId) {
        return vehicleService.getVehiclesByUser(userId);
    }

    // ✅ 4. Delete vehicle
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ 5. Update vehicle kilometers (for user updates)
    @PutMapping("/{id}/kilometers")
    public ResponseEntity<?> updateKilometers(
            @PathVariable Long id,
            @RequestBody Vehicle updatedData
    ) {
        try {
            if (updatedData.getKilometersDriven() == null) {
                return ResponseEntity.badRequest().body("Kilometers value is required");
            }
            Vehicle updatedVehicle = vehicleService.updateKilometers(id, updatedData.getKilometersDriven());
            return ResponseEntity.ok(updatedVehicle);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Failed to update kilometers: " + e.getMessage());
        }
    }
}
