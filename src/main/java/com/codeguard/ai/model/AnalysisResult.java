package com.codeguard.ai.model;

import java.util.List;

public class AnalysisResult {

    private String fileName;
    private String language;
    private int totalIssues;
    private int qualityScore;
    private List<CodeIssue> issues;

    public AnalysisResult() {
    }

    public AnalysisResult(String fileName,
                          String language,
                          int totalIssues,
                          int qualityScore,
                          List<CodeIssue> issues) {

        this.fileName = fileName;
        this.language = language;
        this.totalIssues = totalIssues;
        this.qualityScore = qualityScore;
        this.issues = issues;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getTotalIssues() {
        return totalIssues;
    }

    public void setTotalIssues(int totalIssues) {
        this.totalIssues = totalIssues;
    }

    public int getQualityScore() {
        return qualityScore;
    }

    public void setQualityScore(int qualityScore) {
        this.qualityScore = qualityScore;
    }

    public List<CodeIssue> getIssues() {
        return issues;
    }

    public void setIssues(List<CodeIssue> issues) {
        this.issues = issues;
    }
}