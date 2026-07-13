package com.banking.transfer.client;

import com.banking.transfer.dto.AccountBalanceResponse;
import com.banking.transfer.dto.AccountWithdrawalRequest;
import com.banking.transfer.service.ServiceDiscoveryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class AccountDiscoveryClient {

    private final ServiceDiscoveryClient discoveryClient;
    private final RestTemplate restTemplate;

    @Autowired
    public AccountDiscoveryClient(ServiceDiscoveryClient discoveryClient, RestTemplate restTemplate) {
        this.discoveryClient = discoveryClient;
        this.restTemplate = restTemplate;
    }

    public AccountBalanceResponse getBalance(Long accountId) {
        return discoveryClient.getServiceUrl("ACCOUNT-SERVICE")
                .map(baseUrl -> call(baseUrl + "/api/accounts/" + accountId + "/balance", HttpMethod.GET, null, AccountBalanceResponse.class))
                .orElseGet(this::buildFallbackBalance);
    }

    public AccountBalanceResponse withdraw(Long accountId, AccountWithdrawalRequest request) {
        return discoveryClient.getServiceUrl("ACCOUNT-SERVICE")
                .map(baseUrl -> call(baseUrl + "/api/accounts/" + accountId + "/withdraw", HttpMethod.PUT, request, AccountBalanceResponse.class))
                .orElseGet(() -> buildFallbackBalance());
    }

    public AccountBalanceResponse deposit(Long accountId, AccountWithdrawalRequest request) {
        return discoveryClient.getServiceUrl("ACCOUNT-SERVICE")
                .map(baseUrl -> call(baseUrl + "/api/accounts/" + accountId + "/deposit", HttpMethod.PUT, request, AccountBalanceResponse.class))
                .orElseGet(() -> buildFallbackBalance());
    }

    private <T> T call(String url, HttpMethod method, Object body, Class<T> responseType) {
        try {
            HttpEntity<Object> entity = body == null ? null : new HttpEntity<>(body);
            ResponseEntity<T> response = restTemplate.exchange(url, method, entity, responseType);
            return response.getBody();
        } catch (RestClientException ex) {
            return null;
        }
    }

    private AccountBalanceResponse buildFallbackBalance() {
        AccountBalanceResponse response = new AccountBalanceResponse();
        response.setActive(false);
        response.setBalance(java.math.BigDecimal.ZERO);
        return response;
    }
}
