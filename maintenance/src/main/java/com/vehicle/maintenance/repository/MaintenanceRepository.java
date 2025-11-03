package com.vehicle.maintenance.repository;

import com.vehicle.maintenance.model.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // 🔍 Fetch all maintenance records for a specific vehicle
    List<Maintenance> findByVehicleId(Long vehicleId);

    // 🔍 Fetch all maintenance records for a specific user
    List<Maintenance> findByUserId(Long userId);

    // ✅ Fetch all maintenance records by user's ID (through vehicle.user)
    List<Maintenance> findByVehicle_UserId(Long userId);
}
