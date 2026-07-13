package com.banking.transfer.client;

import com.banking.transfer.service.ServiceDiscoveryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class FraudAuditDiscoveryClient {

    private final ServiceDiscoveryClient discoveryClient;
    private final RestTemplate restTemplate;

    @Autowired
    public FraudAuditDiscoveryClient(ServiceDiscoveryClient discoveryClient, RestTemplate restTemplate) {
        this.discoveryClient = discoveryClient;
        this.restTemplate = restTemplate;
    }

    public void logAudit(Long userId, String action, String serviceName, String status) {
        discoveryClient.getServiceUrl("FRAUD-AUDIT-SERVICE")
                .ifPresent(baseUrl -> {
                    String url = baseUrl + "/api/fraud-audit/audit-logs";
                    Map<String, Object> payload = Map.of(
                            "userId", userId,
                            "action", action,
                            "serviceName", serviceName,
                            "status", status
                    );
                    try {
                        restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(payload), String.class);
                    } catch (RestClientException ignored) {
                        // Fallback: audit logging failure does not block transfer processing
                    }
                });
    }
}
