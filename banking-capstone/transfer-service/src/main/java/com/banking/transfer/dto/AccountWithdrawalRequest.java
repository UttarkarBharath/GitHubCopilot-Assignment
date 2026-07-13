package com.banking.transfer.dto;

import java.math.BigDecimal;

public class AccountWithdrawalRequest {
    private BigDecimal amount;

    public AccountWithdrawalRequest() {
    }

    public AccountWithdrawalRequest(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
