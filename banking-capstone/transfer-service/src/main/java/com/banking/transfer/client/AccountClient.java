package com.banking.transfer.client;

import com.banking.transfer.dto.AccountBalanceResponse;
import com.banking.transfer.dto.AccountWithdrawalRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service")
public interface AccountClient {

    @GetMapping("/api/accounts/{id}/balance")
    AccountBalanceResponse getBalance(@PathVariable("id") Long accountId);

    @PutMapping("/api/accounts/{id}/withdraw")
    AccountBalanceResponse withdraw(@PathVariable("id") Long accountId, @RequestBody AccountWithdrawalRequest request);

    @PutMapping("/api/accounts/{id}/deposit")
    AccountBalanceResponse deposit(@PathVariable("id") Long accountId, @RequestBody AccountWithdrawalRequest request);
}
