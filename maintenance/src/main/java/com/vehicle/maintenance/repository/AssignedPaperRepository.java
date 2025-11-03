package com.vehicle.maintenance.repository;

import com.vehicle.maintenance.model.AssignedPaper;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssignedPaperRepository extends JpaRepository<AssignedPaper, Long> {
    List<AssignedPaper> findByUserId(Long userId);
}
