package com.codeguard.ai.model;

public class CodeSubmission {

    private String fileName;
    private String language;
    private String sourceCode;

    public CodeSubmission() {
    }

    public CodeSubmission(String fileName,
                          String language,
                          String sourceCode) {
        this.fileName = fileName;
        this.language = language;
        this.sourceCode = sourceCode;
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

    public String getSourceCode() {
        return sourceCode;
    }

    public void setSourceCode(String sourceCode) {
        this.sourceCode = sourceCode;
    }
}