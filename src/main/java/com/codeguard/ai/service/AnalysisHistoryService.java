package com.codeguard.ai.service;

import com.codeguard.ai.model.AnalysisReport;
import com.codeguard.ai.model.AnalysisResult;
import com.codeguard.ai.repository.AnalysisReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnalysisHistoryService {

    private final AnalysisReportRepository repository;

    public AnalysisHistoryService(
            AnalysisReportRepository repository) {
        this.repository = repository;
    }

    public AnalysisReport saveReport(AnalysisResult result) {

        AnalysisReport report = new AnalysisReport(
                null,
                LocalDateTime.now(),
                result
        );

        return repository.save(report);
    }

    public List<AnalysisReport> getAllReports() {
        return repository.findAll();
    }

    public AnalysisReport getReportById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Analysis report not found: " + id
                ));
    }

    public void deleteReport(Long id) {
        if (!repository.deleteById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Analysis report not found: " + id
            );
        }
    }
}