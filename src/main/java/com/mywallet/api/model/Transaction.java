package com.mywallet.api.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction {

    /**
     * Unique ID associated with the transaction
     **/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    /**
     * Monetary amount involved in the transaction
     **/
    @Column(nullable = false)
    private BigDecimal amount;


    /**
     * Type of the transaction.</br>
     * The type defines how the transaction affects wallet balances.
     * <ul>
     *     <li>DEPOSIT - funds are added to a wallet</li>
     *     <li>WITHDRAW - funds are removed from a wallet</li>
     *     <li>TRANSFER - funds are moved between two wallets</li>
     * </ul>
     **/
    @Enumerated(EnumType.STRING)
    private TransactionType type;


    /**
     * Timestamp indicating when was created
     **/
    @CreationTimestamp
    private LocalDateTime createdAt;


    /**
     * Wallet that initiated the transaction
     * </br>
     *
     **/
    @ManyToOne()
    private Wallet fromWallet;


    /**
     * Wallet receiving the Transaction
     * </br>
     * This field maybe null for withdrawals where funds leave the system
     **/
    @ManyToOne
    private Wallet toWallet;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Wallet getFromWallet() {
        return fromWallet;
    }

    public void setFromWallet(Wallet fromWallet) {
        this.fromWallet = fromWallet;
    }

    public Wallet getToWallet() {
        return toWallet;
    }

    public void setToWallet(Wallet toWallet) {
        this.toWallet = toWallet;
    }
}
