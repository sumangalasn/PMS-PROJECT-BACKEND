package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.IncomeExpenseReportRequest;
import com.example.dashboard.admin.dto.response.IncomeExpenseReportResponse;
import com.example.dashboard.admin.service.IncomeExpenseReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin/income-expense-reports")
@RequiredArgsConstructor
public class IncomeExpenseReportController {

    private final IncomeExpenseReportService reportService;

    @PostMapping
    public ResponseEntity<IncomeExpenseReportResponse> generateReport(@RequestBody IncomeExpenseReportRequest request) {
        return ResponseEntity.ok(reportService.generateReport(request));
    }

    @GetMapping
    public ResponseEntity<List<IncomeExpenseReportResponse>> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    @GetMapping("/range")
    public ResponseEntity<List<IncomeExpenseReportResponse>> getReportsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(reportService.getReportsByDateRange(start, end));
    }
}
