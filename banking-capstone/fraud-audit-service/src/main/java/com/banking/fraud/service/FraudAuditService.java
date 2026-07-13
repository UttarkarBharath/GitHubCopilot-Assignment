package com.banking.fraud.service;

import com.banking.fraud.dto.AuditLogRequest;
import com.banking.fraud.dto.AuditLogResponse;
import com.banking.fraud.dto.FraudAlertRequest;
import com.banking.fraud.dto.FraudAlertResponse;
import com.banking.fraud.exception.FraudDetectedException;
import com.banking.fraud.entity.AuditLog;
import com.banking.fraud.entity.FraudAlert;
import com.banking.fraud.repository.AuditLogRepository;
import com.banking.fraud.repository.FraudAlertRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FraudAuditService {

    private final FraudAlertRepository fraudAlertRepository;
    private final AuditLogRepository auditLogRepository;

    public FraudAuditService(FraudAlertRepository fraudAlertRepository, AuditLogRepository auditLogRepository) {
        this.fraudAlertRepository = fraudAlertRepository;
        this.auditLogRepository = auditLogRepository;
    }

    public FraudAlertResponse createFraudAlert(FraudAlertRequest request) {
        FraudAlert alert = new FraudAlert();
        alert.setUserId(request.getUserId());
        alert.setAlertType(request.getAlertType());
        alert.setDescription(request.getDescription());
        alert.setAmount(request.getAmount());
        alert.setCreatedAt(LocalDateTime.now());
        alert.setStatus(request.getStatus());
        return toFraudAlertResponse(fraudAlertRepository.save(alert));
    }

    public AuditLogResponse createAuditLog(AuditLogRequest request) {
        AuditLog log = new AuditLog();
        log.setUserId(request.getUserId());
        log.setAction(request.getAction());
        log.setServiceName(request.getServiceName());
        log.setTimestamp(LocalDateTime.now());
        log.setStatus(request.getStatus());
        return toAuditLogResponse(auditLogRepository.save(log));
    }

    public List<FraudAlertResponse> getFraudAlerts() {
        return fraudAlertRepository.findAll().stream().map(this::toFraudAlertResponse).collect(Collectors.toList());
    }

    public List<AuditLogResponse> getAuditLogs() {
        return auditLogRepository.findAll().stream().map(this::toAuditLogResponse).collect(Collectors.toList());
    }

    public boolean evaluateFraudRules(Long userId, BigDecimal amount, int transferCountInMinute, boolean repeatedFailedTransfers) {
        if (amount.compareTo(new BigDecimal("250000")) > 0) {
            createFraudAlert(new FraudAlertRequest());
            throw new FraudDetectedException("Suspicious transfer amount detected");
        }
        if (transferCountInMinute > 5) {
            throw new FraudDetectedException("Unusual transfer frequency detected");
        }
        if (repeatedFailedTransfers) {
            throw new FraudDetectedException("Repeated failed transfer detected");
        }
        return false;
    }

    private FraudAlertResponse toFraudAlertResponse(FraudAlert alert) {
        FraudAlertResponse response = new FraudAlertResponse();
        response.setId(alert.getId());
        response.setUserId(alert.getUserId());
        response.setAlertType(alert.getAlertType());
        response.setDescription(alert.getDescription());
        response.setAmount(alert.getAmount());
        response.setCreatedAt(alert.getCreatedAt());
        response.setStatus(alert.getStatus());
        return response;
    }

    private AuditLogResponse toAuditLogResponse(AuditLog log) {
        AuditLogResponse response = new AuditLogResponse();
        response.setId(log.getId());
        response.setUserId(log.getUserId());
        response.setAction(log.getAction());
        response.setServiceName(log.getServiceName());
        response.setTimestamp(log.getTimestamp());
        response.setStatus(log.getStatus());
        return response;
    }
}
