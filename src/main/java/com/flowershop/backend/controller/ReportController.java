package com.flowershop.backend.controller;

import com.flowershop.backend.dto.ReportDTO;
import com.flowershop.backend.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin
public class ReportController {

    @Autowired
    private ReportService reportService;

    // 👉 Admin report
    @GetMapping
    public ReportDTO getReport() {
        return reportService.getReport();
    }
}