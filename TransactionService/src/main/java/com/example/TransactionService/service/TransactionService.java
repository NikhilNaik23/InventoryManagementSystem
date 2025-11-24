package com.example.TransactionService.service;

import com.example.TransactionService.dto.TransactionDTO;
import com.example.TransactionService.entity.Transaction;
import com.example.TransactionService.repository.TransactionRepository;
import com.example.TransactionService.client.ItemServiceClient;
import com.example.TransactionService.client.SupplierServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private ItemServiceClient itemServiceClient;

    @Autowired
    private SupplierServiceClient supplierServiceClient;

    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        Transaction transaction = new Transaction();
        transaction.setType(transactionDTO.getType());
        transaction.setDate(transactionDTO.getDate());
        transaction.setQuantity(transactionDTO.getQuantity());
        transaction.setItemId(transactionDTO.getItemId());
        transaction.setSupplierId(transactionDTO.getSupplierId());
        transaction.setRemarks(transactionDTO.getRemarks());

        Transaction savedTransaction = transactionRepository.save(transaction);
        System.out.println(" Transaction created: " + savedTransaction.getType() + " (ID: " + savedTransaction.getId() + ")");

        try {
            updateInventory(savedTransaction);
        } catch (Exception e) {
            System.err.println(" Warning: Could not update item quantity: " + e.getMessage());
        }

        return convertToDTO(savedTransaction);
    }

    public TransactionDTO getTransactionById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        return convertToDTO(transaction);
    }

    public List<TransactionDTO> getAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByItemId(Long itemId) {
        return transactionRepository.findByItemId(itemId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsBySupplierId(Long supplierId) {
        return transactionRepository.findBySupplierId(supplierId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private void updateInventory(Transaction transaction) {
        Integer quantityChange = 0;

        switch (transaction.getType()) {
            case PURCHASE:
                quantityChange = transaction.getQuantity();
                break;
            case SALE:
                quantityChange = -transaction.getQuantity();
                break;
            case RETURN:
                quantityChange = transaction.getQuantity();
                break;
            case ADJUSTMENT:
                quantityChange = transaction.getQuantity();
                break;
        }

        itemServiceClient.updateItemQuantity(transaction.getItemId(), quantityChange);
        System.out.println(" Called ItemService to update quantity by " + quantityChange);
    }

    private TransactionDTO convertToDTO(Transaction transaction) {
        TransactionDTO dto = new TransactionDTO();
        dto.setId(transaction.getId());
        dto.setType(transaction.getType());
        dto.setDate(transaction.getDate());
        dto.setQuantity(transaction.getQuantity());
        dto.setItemId(transaction.getItemId());
        dto.setSupplierId(transaction.getSupplierId());
        dto.setRemarks(transaction.getRemarks());
        return dto;
    }
}

