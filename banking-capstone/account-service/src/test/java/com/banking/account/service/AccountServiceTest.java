package com.banking.account.service;

import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.MoneyRequest;
import com.banking.account.dto.OpenAccountRequest;
import com.banking.account.entity.AccountType;
import com.banking.account.entity.BankAccount;
import com.banking.account.exception.InsufficientBalanceException;
import com.banking.account.exception.ResourceNotFoundException;
import com.banking.account.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void openAccount_shouldCreateAccountWhenUnique() {
        OpenAccountRequest request = new OpenAccountRequest();
        request.setAccountNumber("ACC-100");
        request.setCustomerId(1L);
        request.setAccountType(AccountType.SAVINGS);

        when(accountRepository.existsByAccountNumber("ACC-100")).thenReturn(false);
        when(accountRepository.save(any(BankAccount.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AccountResponse response = accountService.openAccount(request);

        assertNotNull(response);
        assertEquals("ACC-100", response.getAccountNumber());
    }

    @Test
    void withdrawMoney_shouldThrowWhenInsufficientBalance() {
        BankAccount account = new BankAccount();
        account.setActive(true);
        account.setBalance(BigDecimal.valueOf(50));

        MoneyRequest request = new MoneyRequest();
        request.setAmount(BigDecimal.valueOf(100));

        when(accountRepository.findById(5L)).thenReturn(Optional.of(account));

        InsufficientBalanceException ex = assertThrows(InsufficientBalanceException.class, () -> accountService.withdrawMoney(5L, request));
        assertEquals("Insufficient balance", ex.getMessage());
    }

    @Test
    void getBalance_shouldThrowWhenAccountMissing() {
        when(accountRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> accountService.getBalance(99L));
        assertEquals("Account not found", ex.getMessage());
    }
}
