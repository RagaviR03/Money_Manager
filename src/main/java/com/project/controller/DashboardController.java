package com.project.controller;

import lombok.*;
import org.springframework.web.bind.annotation.*;

import com.project.service.DashboardService;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public Map<String, Double> summary(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        return dashboardService.getSummary(start, end);
    }
}

