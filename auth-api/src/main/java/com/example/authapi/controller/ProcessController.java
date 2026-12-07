package com.example.authapi.controller;

import com.example.authapi.dto.ProcessRequest;
import com.example.authapi.dto.ProcessResponse;
import com.example.authapi.service.ProcessingService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/process")
public class ProcessController {

    private final ProcessingService processingService;

    public ProcessController(ProcessingService processingService) {
        this.processingService = processingService;
    }

    @PostMapping
    public ResponseEntity<ProcessResponse> process(
            @RequestBody ProcessRequest request,
            Authentication authentication) {

        ProcessResponse response = processingService.process(
                authentication.getName(),
                request.getText());

        return ResponseEntity.ok(response);
    }
}
