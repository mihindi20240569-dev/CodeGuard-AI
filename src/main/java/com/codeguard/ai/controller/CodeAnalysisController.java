package com.codeguard.ai.controller;

import com.codeguard.ai.model.AnalysisResult;
import com.codeguard.ai.model.CodeSubmission;
import com.codeguard.ai.service.CodeAnalysisService;
import com.codeguard.ai.service.AnalysisHistoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
public class CodeAnalysisController {

    private final CodeAnalysisService analysisService;
    private final AnalysisHistoryService historyService;

    public CodeAnalysisController(
            CodeAnalysisService analysisService,
            AnalysisHistoryService historyService) {

        this.analysisService = analysisService;
        this.historyService = historyService;
    }

    @PostMapping("/scan")
    public AnalysisResult scan(
            @RequestBody CodeSubmission submission) {

        AnalysisResult result =
                analysisService.analyze(submission);

        historyService.saveReport(result);

        return result;
    }
}