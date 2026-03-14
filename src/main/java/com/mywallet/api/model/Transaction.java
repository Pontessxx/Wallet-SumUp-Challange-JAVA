package com.mywallet.api.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal amount;

    // Using EnumType.String like array with 3 types:
    //    DEPOSIT,
    //    WITHDRAW,
    //    TRANSFER
    // to ensure that if the order in an enum is changed, there aren't problems. Because it creates one number for each type
    @Enumerated(EnumType.STRING)
    private TransactionType type;


    @CreationTimestamp
    private LocalDateTime createdAt;

    // any transaction must have account address
    @ManyToOne(optional = false)
    private Wallet fromWallet;

    @ManyToOne
    private Wallet toWallet;

}
