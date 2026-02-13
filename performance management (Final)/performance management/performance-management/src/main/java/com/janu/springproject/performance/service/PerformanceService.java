package com.janu.springproject.performance.service;

import com.janu.springproject.performance.model.Performance;
import com.janu.springproject.performance.repository.PerformanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerformanceService {
    @Autowired
    private PerformanceRepository performanceRepository;

    public int validatePerformance(Performance performance) {
        String reportType = performance.getReportType();
        String data = performance.getData();

        if (reportType == null || reportType.trim().isEmpty()) {
            return -1; // Invalid report type
        }

        if (data == null || data.trim().isEmpty()) {
            return -2; // Invalid data
        }

        return 1;
    }

    public Performance savePerformance(Performance performance) {
        return performanceRepository.save(performance);
    }

    public List<Performance> getAllPerformances() {
        return performanceRepository.findAll();
    }

    public Optional<Performance> getPerformanceById(int id) {
        return performanceRepository.findById(id);
    }

    public void deletePerformanceById(int id) {
        performanceRepository.deleteById(id);
    }
}