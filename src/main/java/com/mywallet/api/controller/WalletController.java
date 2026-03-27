package com.mywallet.api.controller;

import com.mywallet.api.dto.WalletRequestDTO;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.WalletService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    /**
     * Creates a new wallet in the system
     * If an initial balance isn't provided, will be initiated with zero
     * Negative balances aren't allowed ( when created )
     *
     * @param request DTO containing the wallet creation data
     * @return the wallet created and persisted in the system
     **/
    @Operation(
            summary = "Create new Wallet",
            description = "Create a new wallet on system\n" +
                    "     * Except when balance isn't there, the balance start with zero.\n" +
                    "     * Balance with numbers below zero isn't permitted"
    )
    @PostMapping
    public Wallet createWallet(@RequestBody WalletRequestDTO request) {
        return walletService.createWallet(request);
    }


    /**
     * Retrives a wallet by its identifier
     *
     * @param id unique identifier of the wallet
     * @return the wallet associated with the ID
     * @throws RuntimeException if the wallet doesn't exist
     **/
    @Operation(
            summary = "Get the Wallet associated with the ID",
            description = "Retrieves a wallet by its identifier"
    )
    @GetMapping("/{id}")
    public  Wallet getWallet(@PathVariable Long id){
        return walletService.getWallet(id);
    }


    /**
     * Retrives the current balance of the wallet
     *
     * @param id unique identifier of the wallet
     * @return the current balance of the wallet
     * @throws RuntimeException if the wallet doesn't exist
     **/
    @Operation(
            summary = "Get the current Balance of the wallet",
            description = "Retrieves the current balance from wallet by its identifier"
    )
    @GetMapping("/{id}/balance")
    public Map<String, BigDecimal> getWalletBalance(@PathVariable Long id) {
        BigDecimal balance = walletService.getWallet(id).getBalance();
        return Map.of("balance", balance);
    }
}