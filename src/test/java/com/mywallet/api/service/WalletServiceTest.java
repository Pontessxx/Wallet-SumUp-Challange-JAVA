package com.mywallet.api.service;

import com.mywallet.api.dto.WalletRequestDTO;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.repository.WalletRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


/**
 * Unit tests for WalletService.
 *
 * This class validates the core business rules for wallet creation
 * and retrieval, ensuring correct behavior for valid and invalid scenarios.
 */
class WalletServiceTest {

    private WalletRepository walletRepository;
    private WalletService walletService;

    /**
     * Initializes mocks and service before each test execution.
     */
    @BeforeEach
    void setup() {
        walletRepository = Mockito.mock(WalletRepository.class);
        walletService = new WalletService(walletRepository);
    }

    /**
     * Tests wallet creation with a valid initial balance.
     *
     *  contains account number and initial balance
     * @return a wallet with the same account number and balance provided
     */
    @Test
    void shouldCreateWalletWithBalance() {

        WalletRequestDTO request = new WalletRequestDTO();
        request.setAccountNumber("ACC1");
        request.setBalance(new BigDecimal("100"));

        Wallet savedWallet = new Wallet();
        savedWallet.setAccountNumber("ACC1");
        savedWallet.setBalance(new BigDecimal("100"));

        when(walletRepository.save(any(Wallet.class))).thenReturn(savedWallet);

        Wallet result = walletService.createWallet(request);

        assertEquals("ACC1", result.getAccountNumber());
        assertEquals(new BigDecimal("100"), result.getBalance());
    }

    /**
     * Tests wallet creation when the initial balance is not provided.
     *
     * contains account number with null balance
     * @return a wallet initialized with zero balance
     */
    @Test
    void shouldCreateWalletWithZeroWhenBalanceIsNull() {

        WalletRequestDTO request = new WalletRequestDTO();
        request.setAccountNumber("ACC1");
        request.setBalance(null);

        Wallet savedWallet = new Wallet();
        savedWallet.setAccountNumber("ACC1");
        savedWallet.setBalance(BigDecimal.ZERO);

        when(walletRepository.save(any(Wallet.class))).thenReturn(savedWallet);

        Wallet result = walletService.createWallet(request);

        assertEquals(BigDecimal.ZERO, result.getBalance());
    }

    /**
     * Tests that wallet creation fails when a negative balance is provided.
     *
     * contains a negative initial balance
     * @throws IllegalArgumentException when balance is less than zero
     */
    @Test
    void shouldFailWhenInitialBalanceIsNegative() {

        WalletRequestDTO request = new WalletRequestDTO();
        request.setAccountNumber("ACC1");
        request.setBalance(new BigDecimal("-10"));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                walletService.createWallet(request)
        );

        assertEquals("Initial balance cannot be negative", exception.getMessage());
    }


    /**
     * Tests retrieval of an existing wallet by ID.
     *
     * identifier of the wallet
     * @return the wallet when found
     */
    @Test
    void shouldReturnWalletWhenExists() {

        Wallet wallet = new Wallet();
        wallet.setAccountNumber("ACC1");
        wallet.setBalance(new BigDecimal("100"));

        when(walletRepository.findById(1L)).thenReturn(Optional.of(wallet));

        Wallet result = walletService.getWallet(1L);

        assertEquals("ACC1", result.getAccountNumber());
    }

    /**
     * Tests that an exception is thrown when the wallet does not exist.
     *
     * identifier of the wallet
     * @throws RuntimeException when wallet is not found
     */
    @Test
    void shouldFailWhenWalletNotFound() {

        when(walletRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                walletService.getWallet(1L)
        );

        assertEquals("Wallet id not found", exception.getMessage());
    }
}