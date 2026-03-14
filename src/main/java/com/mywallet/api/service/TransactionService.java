package com.mywallet.api.service;

import com.mywallet.api.repository.TransactionRepository;
import com.mywallet.api.repository.WalletRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

}
