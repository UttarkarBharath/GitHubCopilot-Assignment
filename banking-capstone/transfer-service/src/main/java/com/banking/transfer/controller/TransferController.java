package com.banking.transfer.controller;

import com.banking.transfer.dto.TransferRequest;
import com.banking.transfer.dto.TransferResponse;
import com.banking.transfer.dto.TransactionResponse;
import com.banking.transfer.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<TransferResponse> transferFunds(@Valid @RequestBody TransferRequest request) {
        return ResponseEntity.ok(transferService.transferFunds(request));
    }

    @GetMapping("/{transferId}/history")
    public ResponseEntity<List<TransactionResponse>> getTransactionHistory(@PathVariable Long transferId) {
        return ResponseEntity.ok(transferService.getTransactionHistory(transferId));
    }
}
