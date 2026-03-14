package com.mywallet.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 *   Represents the Entity wallet in the system</br>
 *   A wallet stores a monetary balance and keeps track of all financial transaction associated with it</br>
 *   Each wallet has a UNIQUE identifier (ID)
 **/
@Entity
public class Wallet {

    /**
     * Unique ID associated with the wallet
     **/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    /**
     * Account number String associated with the wallet
     **/
    private String accountNumber;


    /**
     * Current balance of the wallet</br>
     * Initialize with Zero to ensure that a wallet always starts with a valid monetary value
     **/
    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;


    /**
     * Timestamp indicating when was created
     **/
    @CreationTimestamp
    private LocalDateTime createdAt;


    /**
     * List of transaction where this wallet is the sender </br>
     * Represent the outgoing funds
     **/
    @JsonIgnore
    @OneToMany(mappedBy = "fromWallet")
    private List<Transaction> outgoingTransactions;


    /**
     * List of transaction where this wallet is the receives</br>
     * Represent the incoming funds
     **/
    @JsonIgnore
    @OneToMany(mappedBy = "toWallet")
    private List<Transaction> incomingTransactions;



    // ============== GETTERS ==============

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Transaction> getOutgoingTransactions() {
        return outgoingTransactions;
    }

    public List<Transaction> getIncomingTransactions() {
        return incomingTransactions;
    }


    // ============== SETTERS ==============

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
