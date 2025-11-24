package com.example.InventoryTrackingSystem.service;

import com.example.InventoryTrackingSystem.dto.TransactionDTO;
import com.example.InventoryTrackingSystem.entity.Transaction;
import com.example.InventoryTrackingSystem.entity.Item;
import com.example.InventoryTrackingSystem.repository.TransactionRepository;
import com.example.InventoryTrackingSystem.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private ItemRepository itemRepository;


    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        Transaction transaction = new Transaction();
        transaction.setType(transactionDTO.getType());
        transaction.setDate(transactionDTO.getDate());
        transaction.setQuantity(transactionDTO.getQuantity());
        transaction.setItemId(transactionDTO.getItemId());
        transaction.setSupplierId(transactionDTO.getSupplierId());
        transaction.setRemarks(transactionDTO.getRemarks());

        Transaction savedTransaction = transactionRepository.save(transaction);

        updateInventory(savedTransaction);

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
        Item item = itemRepository.findById(transaction.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + transaction.getItemId()));

        switch (transaction.getType()) {
            case PURCHASE:
                item.setQuantity(item.getQuantity() + transaction.getQuantity());
                break;
            case SALE:
                item.setQuantity(item.getQuantity() - transaction.getQuantity());
                break;
            case RETURN:
                item.setQuantity(item.getQuantity() + transaction.getQuantity());
                break;
            case ADJUSTMENT:
                item.setQuantity(item.getQuantity() + transaction.getQuantity());
                break;
        }
        itemRepository.save(item);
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

