package com.mywallet.api.controller;

import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.WalletService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public Wallet createWallet(@RequestBody Wallet wallet) {
        return walletService.createWallet(wallet);
    }

    @GetMapping("/{id}")
    public  Wallet getWallet(@PathVariable Long id){
        return walletService.getWallet(id);
    }
}