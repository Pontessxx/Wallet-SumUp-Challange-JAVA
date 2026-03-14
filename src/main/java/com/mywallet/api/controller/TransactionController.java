package com.mywallet.api.controller;

import com.mywallet.api.dto.TransactionRequestDTO;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.TransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    /*
    *  TO DO:
    *   - Deposit money to a wallet CONTROLLER
    *   - Withdraw money from a wallet CONTROLLER
    *
    *   Transaction SERVICE and Repository
    * */
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public Wallet deposit(@RequestBody TransactionRequestDTO request){
        return transactionService.deposit(
                request.getWalletId(),
                request.getAmount()
        );
    }
}
