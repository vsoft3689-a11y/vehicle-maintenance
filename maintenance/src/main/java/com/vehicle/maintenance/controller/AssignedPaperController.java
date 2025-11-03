package com.vehicle.maintenance.controller;

import com.vehicle.maintenance.model.AssignedPaper;
import com.vehicle.maintenance.repository.AssignedPaperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assigned-paper")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5500") // adjust port if needed
public class AssignedPaperController {

    private final AssignedPaperRepository repo;

    @PostMapping("/send")
    public ResponseEntity<String> sendReportToUser(@RequestBody AssignedPaper req) {
        repo.save(req);
        return ResponseEntity.ok("Report sent successfully");
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AssignedPaper>> getUserReports(@PathVariable Long userId) {
        return ResponseEntity.ok(repo.findByUserId(userId));
    }
}
