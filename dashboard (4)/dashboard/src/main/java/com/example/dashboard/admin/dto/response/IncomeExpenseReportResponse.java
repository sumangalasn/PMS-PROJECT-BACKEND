package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncomeExpenseReportResponse {
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private double totalIncome;
    private double totalExpense;
    private double netProfit;
}
