package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.IncomeExpenseReportRequest;
import com.example.dashboard.admin.dto.response.IncomeExpenseReportResponse;
import com.example.dashboard.admin.entity.IncomeExpenseReport;
import com.example.dashboard.admin.repository.IncomeExpenseReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IncomeExpenseReportService {

    private final IncomeExpenseReportRepository reportRepository;

    public IncomeExpenseReportResponse generateReport(IncomeExpenseReportRequest request) {
        // In real use, you would sum data from Invoices (Income) and Expenses (Expense)
        // Here, simulate data for example purposes.
        double income = Math.random() * 10000 + 1000;
        double expense = Math.random() * 7000 + 500;

        IncomeExpenseReport report = IncomeExpenseReport.builder()
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalIncome(income)
                .totalExpense(expense)
                .build();

        reportRepository.save(report);
        return mapToResponse(report);
    }

    public List<IncomeExpenseReportResponse> getAllReports() {
        return reportRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<IncomeExpenseReportResponse> getReportsByDateRange(LocalDateTime start, LocalDateTime end) {
        return reportRepository.findByStartDateBetween(start, end).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private IncomeExpenseReportResponse mapToResponse(IncomeExpenseReport report) {
        return IncomeExpenseReportResponse.builder()
                .startDate(report.getStartDate())
                .endDate(report.getEndDate())
                .totalIncome(report.getTotalIncome())
                .totalExpense(report.getTotalExpense())
                .netProfit(report.getTotalIncome() - report.getTotalExpense())
                .build();
    }
}
