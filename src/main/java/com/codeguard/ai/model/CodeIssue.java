package com.codeguard.ai.model;

public class CodeIssue {

    private String type;
    private String severity;
    private int lineNumber;
    private String description;
    private String suggestion;

    public CodeIssue() {
    }

    public CodeIssue(String type,
                     String severity,
                     int lineNumber,
                     String description,
                     String suggestion) {

        this.type = type;
        this.severity = severity;
        this.lineNumber = lineNumber;
        this.description = description;
        this.suggestion = suggestion;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }
}