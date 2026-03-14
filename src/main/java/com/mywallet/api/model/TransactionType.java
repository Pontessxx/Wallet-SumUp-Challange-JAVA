package com.mywallet.api.model;

/**
 * Represents the type of financial transaction
 * defines only the supported transaction operation in the system
 *
 * DEPOSIT: add funds to a wallet balance
 * WITHDRAW: Remove funds from a wallet
 * TRANSFER: Transfer funds between two wallets
 **/
public enum TransactionType {
    DEPOSIT,
    WITHDRAW,
    TRANSFER
}
