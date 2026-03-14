package com.mywallet.api.service;

import com.mywallet.api.dto.WalletRequestDTO;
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
     * Create a new wallet on system</br>
     * Except when balance isn't there, the balance start with zero.</br>
     * Balance with numbers below zero isn't permitted</br>
     *
     * @param request DTO containing the wallet creation data
     * @return wallet created and persisted on system ( db )
     *
     **/
    public Wallet createWallet(WalletRequestDTO request){

        // If balance is null -> start with zero
        Wallet wallet = new Wallet();
        wallet.setAccountNumber(request.getAccountNumber());
        wallet.setBalance(request.getBalance());

        if (wallet.getBalance() == null) {
            wallet.setBalance(BigDecimal.ZERO);
        }

        if (wallet.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        return walletRepository.save(wallet);
    }

    /**
     * Retrives a wallet by its identifier
     *
     * @param id wallet identifier
     * @return wallet found
     * @throws RuntimeException if wallet doesn't exist
     *
     **/
    public Wallet getWallet(Long id){
        return walletRepository.findById(id).orElseThrow(()-> new RuntimeException("Wallet id not found"));
    }
}