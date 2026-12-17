package kh.edu.istad.m2stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 100, nullable = false)
    private String sku;
    @Column(length = 100, nullable = false)
    private String name;
    @Column(columnDefinition = "TEXT") // or can use leng = qty what you want if don't want can use TEXT
    private String description;
    @Column(nullable = false)
    private BigDecimal priceOut;
//    @Column(nullable = false)
//    private Integer quantity;
    @Column(nullable = false)
    private Boolean isAvailable;

    private Integer alertQuantity;

    private String unit;  // unitOfMeasure


    @ManyToOne
    private Category category;

    @ManyToOne
    private Supplier supplier;

    @OneToMany(mappedBy = "product")
    private List<Inventory> inventories;


}
