package com.banking.account.controller;

import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.MoneyRequest;
import com.banking.account.dto.OpenAccountRequest;
import com.banking.account.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> openAccount(@Valid @RequestBody OpenAccountRequest request) {
        return ResponseEntity.ok(accountService.openAccount(request));
    }

    @PutMapping("/{id}/close")
    public ResponseEntity<AccountResponse> closeAccount(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.closeAccount(id));
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountResponse> depositMoney(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return ResponseEntity.ok(accountService.depositMoney(id, request));
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountResponse> withdrawMoney(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return ResponseEntity.ok(accountService.withdrawMoney(id, request));
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<AccountResponse> getBalance(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getBalance(id));
    }
}
