package com.banking.fraud.controller;

import com.banking.fraud.dto.AuditLogRequest;
import com.banking.fraud.dto.AuditLogResponse;
import com.banking.fraud.dto.FraudAlertRequest;
import com.banking.fraud.dto.FraudAlertResponse;
import com.banking.fraud.service.FraudAuditService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fraud-audit")
public class FraudAuditController {

    private final FraudAuditService fraudAuditService;

    public FraudAuditController(FraudAuditService fraudAuditService) {
        this.fraudAuditService = fraudAuditService;
    }

    @PostMapping("/alerts")
    public ResponseEntity<FraudAlertResponse> createFraudAlert(@Valid @RequestBody FraudAlertRequest request) {
        return ResponseEntity.ok(fraudAuditService.createFraudAlert(request));
    }

    @PostMapping("/audit-logs")
    public ResponseEntity<AuditLogResponse> createAuditLog(@Valid @RequestBody AuditLogRequest request) {
        return ResponseEntity.ok(fraudAuditService.createAuditLog(request));
    }

    @GetMapping("/alerts")
    public ResponseEntity<List<FraudAlertResponse>> getFraudAlerts() {
        return ResponseEntity.ok(fraudAuditService.getFraudAlerts());
    }

    @GetMapping("/audit-logs")
    public ResponseEntity<List<AuditLogResponse>> getAuditLogs() {
        return ResponseEntity.ok(fraudAuditService.getAuditLogs());
    }
}
