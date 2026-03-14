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
     * This field is required because every transaction must have a source wallet
     **/
    @ManyToOne(optional = false)
    private Wallet fromWallet;


    /**
     * Wallet receiving the Transaction
     * </br>
     * This field maybe null for withdrawals where funds leave the system
     **/
    @ManyToOne
    private Wallet toWallet;

}
