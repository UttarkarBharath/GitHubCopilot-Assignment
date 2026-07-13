package com.banking.transfer.service;

import com.banking.transfer.client.AccountDiscoveryClient;
import com.banking.transfer.client.FraudAuditDiscoveryClient;
import com.banking.transfer.dto.*;
import com.banking.transfer.entity.TransactionRecord;
import com.banking.transfer.exception.FraudDetectedException;
import com.banking.transfer.exception.InsufficientBalanceException;
import com.banking.transfer.exception.ValidationException;
import com.banking.transfer.entity.Transfer;
import com.banking.transfer.entity.TransferStatus;
import com.banking.transfer.repository.TransactionRecordRepository;
import com.banking.transfer.repository.TransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransferService {

    private static final BigDecimal DAILY_LIMIT = new BigDecimal("500000");

    private final TransferRepository transferRepository;
    private final TransactionRecordRepository transactionRecordRepository;
    private final AccountDiscoveryClient accountDiscoveryClient;
    private final FraudAuditDiscoveryClient fraudAuditDiscoveryClient;

    public TransferService(TransferRepository transferRepository,
                           TransactionRecordRepository transactionRecordRepository,
                           AccountDiscoveryClient accountDiscoveryClient,
                           FraudAuditDiscoveryClient fraudAuditDiscoveryClient) {
        this.transferRepository = transferRepository;
        this.transactionRecordRepository = transactionRecordRepository;
        this.accountDiscoveryClient = accountDiscoveryClient;
        this.fraudAuditDiscoveryClient = fraudAuditDiscoveryClient;
    }

    @Transactional
    public TransferResponse transferFunds(TransferRequest request) {
        if (request.getFromAccountId() != null && request.getFromAccountId().equals(request.getToAccountId())) {
            throw new ValidationException("Source and destination accounts must be different");
        }

        if (transferRepository.findByRequestId(request.getRequestId()).isPresent()) {
            throw new ValidationException("Duplicate transfer request");
        }

        if (request.getAmount().compareTo(DAILY_LIMIT) > 0) {
            throw new ValidationException("Daily transfer limit exceeded");
        }

        AccountBalanceResponse sourceAccount = accountDiscoveryClient.getBalance(request.getFromAccountId());
        if (sourceAccount == null || !sourceAccount.isActive()) {
            fraudAuditDiscoveryClient.logAudit(request.getFromAccountId(), "TRANSFER_REJECTED", "transfer-service", "REJECTED");
            throw new ValidationException("Source account is invalid or closed");
        }
        if (sourceAccount.getBalance().compareTo(request.getAmount()) < 0) {
            fraudAuditDiscoveryClient.logAudit(request.getFromAccountId(), "TRANSFER_REJECTED", "transfer-service", "REJECTED");
            throw new InsufficientBalanceException("Insufficient balance");
        }

        AccountBalanceResponse targetAccount = accountDiscoveryClient.getBalance(request.getToAccountId());
        if (targetAccount == null || !targetAccount.isActive()) {
            fraudAuditDiscoveryClient.logAudit(request.getToAccountId(), "TRANSFER_REJECTED", "transfer-service", "REJECTED");
            throw new ValidationException("Beneficiary account is invalid or closed");
        }

        AccountBalanceResponse withdrawResult = accountDiscoveryClient.withdraw(request.getFromAccountId(), new AccountWithdrawalRequest(request.getAmount()));
        AccountBalanceResponse depositResult = accountDiscoveryClient.deposit(request.getToAccountId(), new AccountWithdrawalRequest(request.getAmount()));

        if (withdrawResult == null || depositResult == null) {
            fraudAuditDiscoveryClient.logAudit(request.getFromAccountId(), "TRANSFER_FALLBACK", "transfer-service", "FALLBACK");
            throw new FraudDetectedException("Account service unavailable; transfer could not be completed");
        }

        Transfer transfer = new Transfer();
        transfer.setFromAccountId(request.getFromAccountId());
        transfer.setToAccountId(request.getToAccountId());
        transfer.setAmount(request.getAmount());
        transfer.setBeneficiaryReference(request.getBeneficiaryReference());
        transfer.setRequestId(request.getRequestId());
        transfer.setStatus(TransferStatus.COMPLETED);
        transfer.setCreatedAt(LocalDateTime.now());
        transfer.setUpdatedAt(LocalDateTime.now());

        Transfer saved = transferRepository.save(transfer);
        transactionRecordRepository.save(new TransactionRecord(saved.getId(), "TRANSFER_COMPLETED", "Funds transferred successfully"));
        fraudAuditDiscoveryClient.logAudit(request.getFromAccountId(), "TRANSFER_COMPLETED", "transfer-service", "SUCCESS");

        return toResponse(saved);
    }

    public List<TransactionResponse> getTransactionHistory(Long transferId) {
        return transactionRecordRepository.findByTransferId(transferId).stream()
                .map(this::toTransactionResponse)
                .collect(Collectors.toList());
    }

    private TransferResponse toResponse(Transfer transfer) {
        TransferResponse response = new TransferResponse();
        response.setId(transfer.getId());
        response.setFromAccountId(transfer.getFromAccountId());
        response.setToAccountId(transfer.getToAccountId());
        response.setAmount(transfer.getAmount());
        response.setBeneficiaryReference(transfer.getBeneficiaryReference());
        response.setRequestId(transfer.getRequestId());
        response.setStatus(transfer.getStatus());
        response.setCreatedAt(transfer.getCreatedAt());
        response.setUpdatedAt(transfer.getUpdatedAt());
        return response;
    }

    private TransactionResponse toTransactionResponse(TransactionRecord record) {
        TransactionResponse response = new TransactionResponse();
        response.setId(record.getId());
        response.setTransferId(record.getTransferId());
        response.setEventType(record.getEventType());
        response.setMessage(record.getMessage());
        response.setCreatedAt(record.getCreatedAt());
        return response;
    }
}
