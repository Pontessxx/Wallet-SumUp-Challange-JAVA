package com.mywallet.api.controller;

import com.mywallet.api.dto.TransactionRequestDTO;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.TransactionService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TransactionController.
 *
 * This class verifies that transaction endpoints correctly handle deposit and withdraw operations,
 * ensuring proper interaction with the service layer and accurate responses.
 */
class TransactionControllerTest {

    /**
     * Tests deposit operation through the controller.
     *
     * Ensures that the controller correctly delegates the deposit request
     * to the service layer and returns the updated wallet with the new balance.
     *
     * walletId identifier of the wallet
     * request contains the amount to be deposited
     * @return the updated wallet after deposit
     */
    @Test
    void shouldDepositMoney() {

        // mock do service
        TransactionService service = mock(TransactionService.class);

        // controller manual
        TransactionController controller = new TransactionController(service);

        Long walletId = 1L;

        TransactionRequestDTO request = new TransactionRequestDTO();
        request.setAmount(new BigDecimal("50"));

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC001");
        wallet.setBalance(new BigDecimal("150"));

        when(service.deposit(walletId, request.getAmount())).thenReturn(wallet);

        Wallet response = controller.deposit(walletId, request);

        assertEquals("ACC001", response.getAccountNumber());
        assertEquals(0, response.getBalance().compareTo(new BigDecimal("150")));
    }

    /**
     * Tests withdraw operation through the controller.
     *
     * Ensures that the controller correctly delegates the withdraw request
     * to the service layer and returns the updated wallet with the new balance.
     *
     * walletId identifier of the wallet
     * request contains the amount to be withdrawn
     * @return the updated wallet after withdraw
     */
    @Test
    void shouldWithdrawMoney() {

        TransactionService service = mock(TransactionService.class);
        TransactionController controller = new TransactionController(service);

        Long walletId = 1L;

        TransactionRequestDTO request = new TransactionRequestDTO();
        request.setAmount(new BigDecimal("50"));

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC002");
        wallet.setBalance(new BigDecimal("150"));

        when(service.withdraw(walletId, request.getAmount())).thenReturn(wallet);

        Wallet response = controller.withdraw(walletId, request);

        assertEquals("ACC002", response.getAccountNumber());
        assertEquals(0, response.getBalance().compareTo(new BigDecimal("150")));
    }
}