package com.codeguard.ai.model;

import java.time.LocalDateTime;

public class AnalysisReport {

    private Long id;
    private LocalDateTime createdAt;
    private AnalysisResult result;

    public AnalysisReport() {
    }

    public AnalysisReport(Long id, LocalDateTime createdAt,
                          AnalysisResult result) {
        this.id = id;
        this.createdAt = createdAt;
        this.result = result;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public AnalysisResult getResult() {
        return result;
    }

    public void setResult(AnalysisResult result) {
        this.result = result;
    }
}