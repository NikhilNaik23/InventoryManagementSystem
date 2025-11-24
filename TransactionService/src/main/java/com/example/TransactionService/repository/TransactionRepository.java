package com.example.TransactionService.repository;

import com.example.TransactionService.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByItemId(Long itemId);

    List<Transaction> findBySupplierId(Long supplierId);
}

