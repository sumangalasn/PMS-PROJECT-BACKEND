package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.FinanceReportRequest;
import com.example.dashboard.admin.dto.response.FinanceReportResponse;
import com.example.dashboard.admin.service.FinanceReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports/finance")
@RequiredArgsConstructor
public class FinanceReportController {

    private final FinanceReportService financeReportService;

    @PostMapping("/filter")
    public ResponseEntity<List<FinanceReportResponse>> getFinanceReport(@RequestBody FinanceReportRequest request) {
        List<FinanceReportResponse> response = financeReportService.getFinanceReports(request);
        return ResponseEntity.ok(response);
    }
}
