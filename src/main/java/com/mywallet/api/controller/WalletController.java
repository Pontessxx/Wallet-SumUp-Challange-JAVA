package com.mywallet.api.controller;

import com.mywallet.api.dto.WalletRequest;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.WalletService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @Operation(
            summary = "Create new Wallet",
            description = "Create a new wallet on system\n" +
                    "     * Except when balance isn't there, the balance start with zero.\n" +
                    "     * Balance with numbers below zero isn't permitted"
    )
    @PostMapping
    public Wallet createWallet(@RequestBody WalletRequest request) {
        return walletService.createWallet(request);
    }

    @GetMapping("/{id}")
    public  Wallet getWallet(@PathVariable Long id){
        return walletService.getWallet(id);
    }

    @GetMapping("/{id}/balance")
    public BigDecimal getWalletBalance(@PathVariable Long id){
        return walletService.getWallet(id).getBalance();
    }
}