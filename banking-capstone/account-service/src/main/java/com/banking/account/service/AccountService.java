package com.banking.account.service;

import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.MoneyRequest;
import com.banking.account.dto.OpenAccountRequest;
import com.banking.account.entity.BankAccount;
import com.banking.account.exception.InsufficientBalanceException;
import com.banking.account.exception.ResourceNotFoundException;
import com.banking.account.exception.ValidationException;
import com.banking.account.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountResponse openAccount(OpenAccountRequest request) {
        if (accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new ValidationException("Account number already exists");
        }

        BankAccount account = new BankAccount();
        account.setCustomerId(request.getCustomerId());
        account.setAccountNumber(request.getAccountNumber());
        account.setAccountType(request.getAccountType());
        account.setBalance(BigDecimal.ZERO);
        account.setActive(true);

        return toResponse(accountRepository.save(account));
    }

    @Transactional
    public AccountResponse closeAccount(Long accountId) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        if (!account.isActive()) {
            throw new ValidationException("Account is already closed");
        }
        account.setActive(false);
        return toResponse(accountRepository.save(account));
    }

    @Transactional
    public AccountResponse depositMoney(Long accountId, MoneyRequest request) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        if (!account.isActive()) {
            throw new ValidationException("Account is closed");
        }
        account.setBalance(account.getBalance().add(request.getAmount()));
        return toResponse(accountRepository.save(account));
    }

    @Transactional
    public AccountResponse withdrawMoney(Long accountId, MoneyRequest request) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        if (!account.isActive()) {
            throw new ValidationException("Account is closed");
        }
        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(request.getAmount()));
        return toResponse(accountRepository.save(account));
    }

    public AccountResponse getBalance(Long accountId) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        return toResponse(account);
    }

    private AccountResponse toResponse(BankAccount account) {
        AccountResponse response = new AccountResponse();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setCustomerId(account.getCustomerId());
        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());
        response.setActive(account.isActive());
        return response;
    }
}
