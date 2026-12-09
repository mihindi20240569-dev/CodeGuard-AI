package com.codeguard.ai.controller;

import com.codeguard.ai.model.AnalysisReport;
import com.codeguard.ai.service.AnalysisHistoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
public class AnalysisHistoryController {

    private final AnalysisHistoryService historyService;

    public AnalysisHistoryController(
            AnalysisHistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping
    public List<AnalysisReport> getAllReports() {
        return historyService.getAllReports();
    }

    @GetMapping("/{id}")
    public AnalysisReport getReportById(
            @PathVariable Long id) {
        return historyService.getReportById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReport(@PathVariable Long id) {
        historyService.deleteReport(id);
    }
}