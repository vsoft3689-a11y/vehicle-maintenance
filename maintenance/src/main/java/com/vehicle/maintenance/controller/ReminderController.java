package com.vehicle.maintenance.controller;

import com.vehicle.maintenance.model.Reminder;
import com.vehicle.maintenance.service.ReminderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@CrossOrigin(origins = "*")
public class ReminderController {

    @Autowired
    private ReminderService reminderService;

    @GetMapping
    public List<Reminder> getAllReminders() {
        return reminderService.getAllReminders();
    }

    @GetMapping("/vehicle/{vehicleId}")
    public List<Reminder> getRemindersByVehicle(@PathVariable Long vehicleId) {
        return reminderService.getRemindersByVehicle(vehicleId);
    }

    @PostMapping
    public Reminder saveReminder(@RequestBody Reminder reminder) {
        return reminderService.saveReminder(reminder);
    }

    @DeleteMapping("/{id}")
    public void deleteReminder(@PathVariable Long id) {
        reminderService.deleteReminder(id);
    }
}
