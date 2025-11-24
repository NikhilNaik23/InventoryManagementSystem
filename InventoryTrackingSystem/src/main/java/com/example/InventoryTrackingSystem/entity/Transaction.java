package com.example.InventoryTrackingSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Long itemId;

    @Column(nullable = false)
    private Long supplierId;

    @Column(length = 500)
    private String remarks;

    public enum TransactionType {
        PURCHASE, SALE, RETURN, ADJUSTMENT
    }
}

