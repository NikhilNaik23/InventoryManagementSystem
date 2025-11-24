package com.example.InventoryTrackingSystem.dto;

import com.example.InventoryTrackingSystem.entity.Transaction.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {

    private Long id;
    private TransactionType type;
    private LocalDateTime date;
    private Integer quantity;
    private Long itemId;
    private Long supplierId;
    private String remarks;
}

