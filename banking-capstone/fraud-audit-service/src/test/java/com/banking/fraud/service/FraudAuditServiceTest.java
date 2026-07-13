package com.banking.fraud.service;

import com.banking.fraud.dto.FraudAlertRequest;
import com.banking.fraud.entity.FraudAlert;
import com.banking.fraud.repository.FraudAlertRepository;
import com.banking.fraud.repository.AuditLogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FraudAuditServiceTest {

    @Mock
    private FraudAlertRepository fraudAlertRepository;
    @Mock
    private AuditLogRepository auditLogRepository;

    @InjectMocks
    private FraudAuditService fraudAuditService;

    @Test
    void createFraudAlert_shouldPersistAlert() {
        FraudAlertRequest request = new FraudAlertRequest();
        request.setUserId(100L);
        request.setAlertType("SUSPICIOUS_TRANSFER");
        request.setDescription("Suspicious transfer");
        request.setAmount(java.math.BigDecimal.valueOf(1000));
        request.setStatus("PENDING");

        when(fraudAlertRepository.save(any(FraudAlert.class))).thenAnswer(invocation -> invocation.getArgument(0));

        com.banking.fraud.dto.FraudAlertResponse response = fraudAuditService.createFraudAlert(request);

        assertNotNull(response);
        assertEquals("PENDING", response.getStatus());
        verify(fraudAlertRepository).save(any(FraudAlert.class));
    }

    @Test
    void getFraudAlerts_shouldReturnList() {
        when(fraudAlertRepository.findAll()).thenReturn(List.of(new FraudAlert()));

        java.util.List<com.banking.fraud.dto.FraudAlertResponse> alerts = fraudAuditService.getFraudAlerts();

        assertEquals(1, alerts.size());
    }
}
