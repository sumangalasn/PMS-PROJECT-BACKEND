package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.FinanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FinanceReportRepository extends JpaRepository<FinanceReport, Long> {
    List<FinanceReport> findByReportDateBetweenAndCurrency(LocalDate startDate, LocalDate endDate, String currency);
}
