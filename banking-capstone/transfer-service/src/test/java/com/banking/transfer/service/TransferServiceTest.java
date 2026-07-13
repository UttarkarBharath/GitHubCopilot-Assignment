package com.banking.transfer.service;

import com.banking.transfer.client.AccountDiscoveryClient;
import com.banking.transfer.client.FraudAuditDiscoveryClient;
import com.banking.transfer.dto.TransferRequest;
import com.banking.transfer.entity.TransactionRecord;
import com.banking.transfer.exception.ValidationException;
import com.banking.transfer.repository.TransactionRecordRepository;
import com.banking.transfer.repository.TransferRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private TransferRepository transferRepository;
    @Mock
    private TransactionRecordRepository transactionRecordRepository;
    @Mock
    private AccountDiscoveryClient accountDiscoveryClient;
    @Mock
    private FraudAuditDiscoveryClient fraudAuditDiscoveryClient;

    @InjectMocks
    private TransferService transferService;

    @Test
    void createTransfer_shouldRejectSameAccountTransfer() {
        TransferRequest request = new TransferRequest();
        request.setFromAccountId(1L);
        request.setToAccountId(1L);
        request.setAmount(BigDecimal.valueOf(100));

        ValidationException ex = assertThrows(ValidationException.class, () -> transferService.transferFunds(request));
        assertEquals("Source and destination accounts must be different", ex.getMessage());
    }

    @Test
    void getTransactionHistory_shouldReturnHistory() {
        when(transactionRecordRepository.findByTransferId(1L)).thenReturn(java.util.List.of(new TransactionRecord()));

        java.util.List<com.banking.transfer.dto.TransactionResponse> responses = transferService.getTransactionHistory(1L);

        assertEquals(1, responses.size());
    }
}
