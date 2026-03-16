package com.mywallet.api.dto;

import java.math.BigDecimal;

public class TransactionRequestDTO {

    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
