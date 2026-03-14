package com.mywallet.api.repository;

import com.mywallet.api.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
/**
* Repository interface responsible for data access Operations
 *
 * This interface extends , witch provides build-in CRUD operation such as
 *
 * <ul>
 *     <li>save() - persists a wallet in the database</li>
 *     <li>findById() - retrieves a wallet by its ID</li>
 *     <li>findAll() - retrieves all wallets</li>
 *     <li>deleteById() - deletes a wallet by its ID</li>
 * </ul>
 *
 *
**/
public interface WalletRepository extends JpaRepository<Wallet, Long> {
}