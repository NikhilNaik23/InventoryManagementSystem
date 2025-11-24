package com.example.InventoryTrackingSystem.controller;

import com.example.InventoryTrackingSystem.dto.TransactionDTO;
import com.example.InventoryTrackingSystem.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionDTO> createTransaction(@RequestBody TransactionDTO transactionDTO) {
        TransactionDTO createdTransaction = transactionService.createTransaction(transactionDTO);
        return new ResponseEntity<>(createdTransaction, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDTO> getTransactionById(@PathVariable Long id) {
        TransactionDTO transaction = transactionService.getTransactionById(id);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/item/{itemId}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByItemId(@PathVariable Long itemId) {
        List<TransactionDTO> transactions = transactionService.getTransactionsByItemId(itemId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/supplier/{supplierId}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsBySupplierId(@PathVariable Long supplierId) {
        List<TransactionDTO> transactions = transactionService.getTransactionsBySupplierId(supplierId);
        return ResponseEntity.ok(transactions);
    }
}

