package com.mywallet.api.controller;

import com.mywallet.api.dto.WalletRequestDTO;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.WalletService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for WalletController.
 *
 * This class validates the behavior of controller endpoints by mocking the service layer,
 * ensuring that requests are correctly handled and responses are properly returned.
 */
class WalletControllerTest {

    /**
     * Tests wallet creation through the controller.
     *
     * Ensures that a valid request is passed to the service layer and
     * the response contains the correct account number and balance.
     *
     * contains account number and initial balance
     * @return the created wallet with expected values
     */
    @Test
    void shouldCreateWallet() {

        // mock service
        WalletService service = mock(WalletService.class);

        // controller manual
        WalletController controller = new WalletController(service);

        WalletRequestDTO request = new WalletRequestDTO();
        request.setAccountNumber("ACC1");
        request.setBalance(new BigDecimal("100"));

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC1");
        wallet.setBalance(new BigDecimal("100"));

        when(service.createWallet(request)).thenReturn(wallet);

        Wallet response = controller.createWallet(request);

        assertEquals("ACC1", response.getAccountNumber());
        assertEquals(0, response.getBalance().compareTo(new BigDecimal("100")));
    }

    /**
     * Tests retrieval of a wallet by ID through the controller.
     *
     * Ensures that the controller correctly delegates the request
     * to the service and returns the expected wallet data.
     *
     *identifier of the wallet
     * @return the wallet when found
     */
    @Test
    void shouldReturnWallet() {

        WalletService service = mock(WalletService.class);
        WalletController controller = new WalletController(service);

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC1");
        wallet.setBalance(new BigDecimal("200"));

        when(service.getWallet(1L)).thenReturn(wallet);

        Wallet response = controller.getWallet(1L);

        assertEquals("ACC1", response.getAccountNumber());
    }

    /**
     * Tests retrieval of wallet balance through the controller.
     *
     * Ensures that the controller returns the balance wrapped in a map
     * and that the value matches the expected amount.
     *
     * identifier of the wallet
     * @return a map containing the wallet balance
     */
    @Test
    void shouldReturnBalance() {

        WalletService service = mock(WalletService.class);
        WalletController controller = new WalletController(service);

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC1");
        wallet.setBalance(new BigDecimal("300"));

        when(service.getWallet(1L)).thenReturn(wallet);

        // 👇 RECEBE COMO MAP (igual o controller retorna)
        Map<String, BigDecimal> response = controller.getWalletBalance(1L);

        // 👇 PEGA O VALOR DO MAP
        BigDecimal balance = response.get("balance");

        assertEquals(0, balance.compareTo(new BigDecimal("300")));
    }

    /**
     * Tests behavior when attempting to retrieve a non-existent wallet.
     *
     * Ensures that the controller propagates the exception thrown by the service layer.
     *
     * identifier of the wallet
     * @throws RuntimeException when wallet is not found
     */
    @Test
    void shouldThrowWhenWalletNotFound() {

        WalletService service = mock(WalletService.class);
        WalletController controller = new WalletController(service);

        when(service.getWallet(1L))
                .thenThrow(new RuntimeException("Wallet id not found"));

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                controller.getWallet(1L)
        );

        assertEquals("Wallet id not found", exception.getMessage());
    }
}