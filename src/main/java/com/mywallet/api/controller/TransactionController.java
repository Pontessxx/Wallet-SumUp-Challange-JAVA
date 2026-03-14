package com.mywallet.api.controller;

import com.mywallet.api.dto.TransactionRequestDTO;
import com.mywallet.api.model.Wallet;
import com.mywallet.api.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    /**
     * Deposits money into an existing wallet<br>
     *This operation increases the balance of the specified wallet
     *
     * @param request DTO containing the wallet identifier and the amount
     *                to be deposited.
     * @return the updated {@link Wallet} with the new balance after the deposit.
     *
     * @throws IllegalArgumentException if the amount is negative or zero
     * @throws RuntimeException if the wallet does not exist
     **/
    @Operation(
            summary = "Deposit money in wallet",
            description = "Adds money to a wallet. The transaction originates from the system (fromWallet = null)."
    )
    @PostMapping("/deposit")
    public Wallet deposit(@RequestBody TransactionRequestDTO request){
        return transactionService.deposit(
                request.getWalletId(),
                request.getAmount()
        );
    }

    /**
     * Withdraws money from an existing wallet
     * <br>
     * This operation decreases the balance of the specified wallet
     *
     * @param request DTO containing the wallet identifier and the amount
     *                to be withdrawn.
     * @return the updated {@link Wallet} with the new balance after the withdrawal.
     *
     * @throws IllegalArgumentException if the amount is negative or zero
     * @throws IllegalStateException if the wallet does not have sufficient balance
     * @throws RuntimeException if the wallet does not exist
     **/
    @Operation(
            summary = "Withdraw money in wallet",
            description = "Removes money from a wallet. The transaction leaves the system (toWallet = null)."
    )
    @PostMapping("/withdraw")
    public Wallet withdraw(@RequestBody TransactionRequestDTO request){
        return transactionService.withdraw(
                request.getWalletId(),
                request.getAmount()
        );
    }

}
