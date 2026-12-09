package com.codeguard.ai.controller;

import com.codeguard.ai.model.AnalysisResult;
import com.codeguard.ai.model.CodeSubmission;
import com.codeguard.ai.service.CodeAnalysisService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
public class CodeAnalysisController {

    private final CodeAnalysisService analysisService;

    public CodeAnalysisController(
            CodeAnalysisService analysisService) {

        this.analysisService = analysisService;
    }

    @PostMapping("/scan")
    public AnalysisResult scan(
            @RequestBody CodeSubmission submission) {

        return analysisService.analyze(submission);
    }
}