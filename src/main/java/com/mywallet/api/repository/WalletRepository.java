package com.mywallet.api.repository;

import com.mywallet.api.model.Wallet;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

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

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT w FROM Wallet w WHERE w.id = :id")
    Optional<Wallet> findByIdForUpdate(@Param("id") Long id);
}