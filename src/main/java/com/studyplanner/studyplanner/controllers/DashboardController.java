package com.studyplanner.studyplanner.controllers;

import com.studyplanner.studyplanner.dto.DashboardSummaryResponse;
import com.studyplanner.studyplanner.services.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/summary/{userId}")
    public DashboardSummaryResponse getSummary(@PathVariable Long userId) {
        return service.getSummary(userId);
    }
}