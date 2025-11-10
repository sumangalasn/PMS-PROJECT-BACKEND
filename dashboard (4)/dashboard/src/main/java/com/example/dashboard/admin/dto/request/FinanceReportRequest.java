package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinanceReportRequest {
    private LocalDate startDate;
    private LocalDate endDate;
    private String currency;
}
