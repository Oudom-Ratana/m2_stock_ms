package kh.edu.istad.m2stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "stock_transactions")
public class StockTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    @Column(nullable = false)
    private Integer quantity;
    @Column(nullable = false)
    private Instant createdAt;


    @Enumerated(EnumType.STRING)
    private StockTransactionType type;
    @Column(length = 150)
    private String note;
    @Column(length = 50)
    private String reference;

    @ManyToOne
    private Product product;
    @ManyToOne
    private WareHouse wareHouse;
}
