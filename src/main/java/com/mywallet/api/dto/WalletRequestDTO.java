package com.mywallet.api.dto;

import java.math.BigDecimal;


/**
 * DTO (Data Transfer Object) - Wallet request
 *
 * Contains the required data for POST request, returning o
 * All fields are mandatory and validated according to business rules.
 */
public class WalletRequestDTO {

    private String accountNumber;
    private BigDecimal balance;

    // ============== GETTERS ==============

    /**
     * Gets the AccountNumber wallet
     * @return accountNumber
     **/
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Gets the Balance from the selected wallet
    * @return balance
    **/
    public BigDecimal getBalance() {
        return balance;
    }


    // ============== SETTERS ==============

    /**
     * Set the AccountNumber wallet
     * @param accountNumber new wallet to be set
     **/
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    /**
     * Set the Balance in your wallet
     * @param balance new wallet to be set
     **/
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}