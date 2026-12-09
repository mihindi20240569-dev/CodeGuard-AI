package com.codeguard.ai.repository;

import com.codeguard.ai.model.AnalysisReport;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AnalysisReportRepository {

    private final Map<Long, AnalysisReport> reports =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator =
            new AtomicLong(1);

    public AnalysisReport save(AnalysisReport report) {

        if (report.getId() == null) {
            report.setId(idGenerator.getAndIncrement());
        }

        reports.put(report.getId(), report);

        return report;
    }

    public List<AnalysisReport> findAll() {
        return new ArrayList<>(reports.values());
    }

    public Optional<AnalysisReport> findById(Long id) {
        return Optional.ofNullable(reports.get(id));
    }

    public boolean deleteById(Long id) {
        return reports.remove(id) != null;
    }
}