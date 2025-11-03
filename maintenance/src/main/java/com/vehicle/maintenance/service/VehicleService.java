package com.vehicle.maintenance.service;

import com.vehicle.maintenance.model.User;
import com.vehicle.maintenance.model.Vehicle;
import com.vehicle.maintenance.repository.UserRepository;
import com.vehicle.maintenance.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Add new vehicle
    public Vehicle addVehicle(Long userId, Vehicle vehicle) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        vehicle.setUser(user);

        // Default km to 0 if null
        if (vehicle.getKilometersDriven() == null) {
            vehicle.setKilometersDriven(0);
        }

        return vehicleRepository.save(vehicle);
    }

    // ✅ Get all vehicles (Admin)
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // ✅ Get vehicles by user
    public List<Vehicle> getVehiclesByUser(Long userId) {
        return vehicleRepository.findByUserId(userId);
    }

    // ✅ Delete a vehicle
    public void deleteVehicle(Long id) {
        if (vehicleRepository.existsById(id)) {
            vehicleRepository.deleteById(id);
        } else {
            throw new RuntimeException("Vehicle not found with ID: " + id);
        }
    }

    // ✅ Update kilometers driven
    public Vehicle updateKilometers(Long id, Integer kilometersDriven) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with ID: " + id));

        vehicle.setKilometersDriven(kilometersDriven);
        return vehicleRepository.save(vehicle);
    }
}
