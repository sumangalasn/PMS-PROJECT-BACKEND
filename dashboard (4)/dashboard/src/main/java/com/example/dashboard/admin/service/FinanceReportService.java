package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.FinanceReportRequest;
import com.example.dashboard.admin.dto.response.FinanceReportResponse;
import com.example.dashboard.admin.entity.FinanceReport;
import com.example.dashboard.admin.repository.FinanceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FinanceReportService {

    private final FinanceReportRepository financeReportRepository;

    public List<FinanceReportResponse> getFinanceReports(FinanceReportRequest request) {
        List<FinanceReport> reports = financeReportRepository
                .findByReportDateBetweenAndCurrency(request.getStartDate(), request.getEndDate(), request.getCurrency());

        return reports.stream()
                .map(r -> FinanceReportResponse.builder()
                        .reportDate(r.getReportDate())
                        .earnings(r.getEarnings())
                        .currency(r.getCurrency())
                        .build())
                .collect(Collectors.toList());
    }
}
