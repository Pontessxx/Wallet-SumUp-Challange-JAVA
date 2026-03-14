package com.mywallet.api.service;

import com.mywallet.api.model.Wallet;
import com.mywallet.api.repository.TransactionRepository;
import com.mywallet.api.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransactionService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(
            WalletRepository walletRepository,
            TransactionRepository transactionRepository
    ) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    public Wallet deposit(Long walletId, BigDecimal amount) {
        /*
        *  Todo here
        * */
    }

    public Wallet withdraw(Long walletId, BigDecimal amount) {
        /*
        *  Todo here
        * */
    }
}
