package com.chawla2504.bfhl.controller;

import com.chawla2504.bfhl.dto.BfhlRequest;
import com.chawla2504.bfhl.dto.BfhlResponse;
import com.chawla2504.bfhl.dto.HealthResponse;
import com.chawla2504.bfhl.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(bfhlService.getHealth());
    }

    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processBfhl(@RequestBody BfhlRequest request) {
        return ResponseEntity.ok(bfhlService.processData(request));
    }
}
