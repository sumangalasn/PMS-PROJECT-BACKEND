package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.IncomeExpenseReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IncomeExpenseReportRepository extends JpaRepository<IncomeExpenseReport, Long> {
    List<IncomeExpenseReport> findByStartDateBetween(LocalDateTime start, LocalDateTime end);
}
