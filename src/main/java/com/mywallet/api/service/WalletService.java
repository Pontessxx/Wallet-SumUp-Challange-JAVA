package com.mywallet.api.service;

import com.mywallet.api.model.Wallet;
import com.mywallet.api.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    /**
     * TODO:
     * View a wallet balance
     * Deposit money to a wallet
     * Withdraw money from a wallet
     */
    public Wallet createWallet(Wallet wallet) {

        // If balance is null -> start with zero
        if (wallet.getBalance() == null) {
            wallet.setBalance(BigDecimal.ZERO);
        }
        // the balance can not be smaller than zero when created
        if (wallet.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        return walletRepository.save(wallet);
    }

    public Wallet getWallet(Long id){
        return walletRepository.findById(id).orElseThrow(()-> new RuntimeException("Wallet id not found"));
    }
}