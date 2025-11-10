package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinanceReportResponse {
    private LocalDate reportDate;
    private Double earnings;
    private String currency;
}
