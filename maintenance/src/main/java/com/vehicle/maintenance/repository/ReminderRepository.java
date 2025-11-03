package com.vehicle.maintenance.repository;

import com.vehicle.maintenance.model.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByVehicleId(Long vehicleId);
}
