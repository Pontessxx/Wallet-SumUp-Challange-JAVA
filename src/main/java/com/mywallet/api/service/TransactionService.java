package com.mywallet.api.service;

import com.mywallet.api.model.Transaction;
import com.mywallet.api.model.TransactionType;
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


    /**
     *  Deposit money into awallet
     *
     * @param walletId identifier
     * @param amount deposit money
     * @return the updated {@link Wallet} entity containing the new balance
     * @throws RuntimeException if the wallet does not exist
     * */
    public Wallet deposit(Long walletId, BigDecimal amount) {

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found")); // Runtime when wallet doesn't exist

        // add to SUM the amount in balance
        wallet.setBalance(wallet.getBalance().add(amount));

        Transaction transaction = new Transaction();

        // set and save the new amount
        transaction.setAmount(amount);
        transaction.setType(TransactionType.DEPOSIT);
        transaction.setFromWallet(wallet);

        transactionRepository.save(transaction);
        //return save wallet
        return walletRepository.save(wallet);
    }


    /**
     *  Decrease money into wallet
     *
     * @param walletId identifier
     * @param amount deposit money
     * @return the updated {@link Wallet} entity containing the new balance
     * @throws RuntimeException if the wallet does not exist
     * @throws RuntimeException if the wallet does not have sufficient balance
     * */
    public Wallet withdraw(Long walletId, BigDecimal amount) {

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found")); // Runtime when wallet doesn't exist

        // Conditional if wallet doesn't have enouth money
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        // operation subtract
        wallet.setBalance(wallet.getBalance().subtract(amount));

        Transaction transaction = new Transaction();

        // set and save the new amount
        transaction.setAmount(amount);
        transaction.setType(TransactionType.WITHDRAW);
        transaction.setFromWallet(wallet);

        transactionRepository.save(transaction);
        //return save wallet
        return walletRepository.save(wallet);
    }
}
