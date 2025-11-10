package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncomeExpenseReportRequest {
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String duration; // Example: "Last 30 Days"
}
