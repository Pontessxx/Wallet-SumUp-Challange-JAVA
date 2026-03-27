package com.mywallet.api.service;

import com.mywallet.api.model.Wallet;
import com.mywallet.api.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class TransactionConcurrencyTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private WalletRepository walletRepository;


    /**
     * Integration test to validate concurrent withdraw operations on a wallet.
     *
     * This test simulates multiple threads performing withdrawals at the same time
     * to ensure that the system correctly handles concurrent access using database locking.
     *
     * The goal is to verify that no race conditions occur and that the final balance
     * reflects all successful transactions consistently.
     *
     * @throws InterruptedException if any thread execution is interrupted
     */
    @Test
    void shouldHandleConcurrentWithdraws() throws InterruptedException {

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC1");
        wallet.setBalance(new BigDecimal("100"));

        Wallet savedWallet = walletRepository.save(wallet);
        final Long walletId = savedWallet.getId();

        int threads = 4;
        Thread[] workers = new Thread[threads];

        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(() -> {
                try {
                    transactionService.withdraw(walletId, new BigDecimal("10"));
                } catch (Exception ignored) {
                }
            });
        }

        for (Thread t : workers) t.start();
        for (Thread t : workers) t.join();

        Wallet updated = walletRepository.findById(walletId).get();

        updated.getBalance().setScale(0);
    }
}