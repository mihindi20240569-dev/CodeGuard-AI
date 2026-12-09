package com.codeguard.ai.service;

import com.codeguard.ai.model.AnalysisResult;
import com.codeguard.ai.model.CodeIssue;
import com.codeguard.ai.model.CodeSubmission;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CodeAnalysisService {

    public AnalysisResult analyze(CodeSubmission submission) {

        if (submission == null ||
                submission.getSourceCode() == null ||
                submission.getSourceCode().isBlank()) {
            throw new IllegalArgumentException(
                    "Source code cannot be empty"
            );
        }

        List<CodeIssue> issues = new ArrayList<>();

        String[] lines = submission.getSourceCode().split("\\R");

        for (int i = 0; i < lines.length; i++) {

            String line = lines[i].trim();
            int lineNumber = i + 1;

            // Rule 1: Potential hardcoded passwords
            if (line.matches(
                    "(?i).*\\b(password|secret|apiKey)\\s*=\\s*\"[^\"]+\".*")) {

                issues.add(new CodeIssue(
                        "Hardcoded Secret",
                        "HIGH",
                        lineNumber,
                        "A potential secret is stored in source code.",
                        "Use environment variables or a secrets manager."
                ));
            }

            // Rule 2: Debug print statements
            if (line.contains("System.out.println(")) {

                issues.add(new CodeIssue(
                        "Debug Statement",
                        "LOW",
                        lineNumber,
                        "A console print statement was detected.",
                        "Use a proper logging framework where appropriate."
                ));
            }

            // Rule 3: Unfinished TODO comments
            if (line.contains("//") && line.contains("TODO")) {

                issues.add(new CodeIssue(
                        "Unfinished Task",
                        "LOW",
                        lineNumber,
                        "An unfinished TODO comment was detected.",
                        "Review and complete the pending task."
                ));
            }

            // Rule 4: Excessively long lines
            if (lines[i].length() > 120) {

                issues.add(new CodeIssue(
                        "Long Line",
                        "LOW",
                        lineNumber,
                        "The line exceeds 120 characters.",
                        "Split the line to improve readability."
                ));
            }

            // Rule 5: Potential unsafe SQL construction
            if (line.toUpperCase().contains("SELECT ") &&
                    line.contains("+")) {

                issues.add(new CodeIssue(
                        "Potential SQL Injection",
                        "HIGH",
                        lineNumber,
                        "SQL may be constructed using string concatenation.",
                        "Use parameterized queries or PreparedStatement."
                ));
            }

            // Rule 6: Empty catch block on one line
            if (line.matches(
                    ".*\\bcatch\\s*\\([^)]*\\)\\s*\\{\\s*\\}.*")) {

                issues.add(new CodeIssue(
                        "Empty Catch Block",
                        "MEDIUM",
                        lineNumber,
                        "An exception may be silently ignored.",
                        "Handle or log the exception appropriately."
                ));
            }
        }

        int qualityScore = calculateQualityScore(issues);

        return new AnalysisResult(
                submission.getFileName(),
                submission.getLanguage(),
                issues.size(),
                qualityScore,
                issues
        );
    }

    private int calculateQualityScore(List<CodeIssue> issues) {

        int score = 100;

        for (CodeIssue issue : issues) {

            switch (issue.getSeverity()) {

                case "HIGH":
                    score -= 15;
                    break;

                case "MEDIUM":
                    score -= 10;
                    break;

                case "LOW":
                    score -= 5;
                    break;

                default:
                    break;
            }
        }

        return Math.max(0, score);
    }
}