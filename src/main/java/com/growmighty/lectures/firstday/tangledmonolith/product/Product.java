package com.growmighty.lectures.firstday.tangledmonolith.product;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long sellerId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Lob
    private String description;

    private Product(Long sellerId, String name, BigDecimal price, Integer stockQuantity, String description) {
        validationStockQuantity(stockQuantity);
        this.sellerId = sellerId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.description = description;
    }

    public static Product create(Long sellerId, String name, BigDecimal price, Integer stockQuantity, String description) {
        return new Product(sellerId, name, price, stockQuantity, description);
    }

    public void decreaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("0개 이하 수량은 차감할 수 없습니다.");
        }

        if (this.stockQuantity < quantity) {
            throw new IllegalStateException("재고가 부족합니다. product=" + this.name);
        }

        this.stockQuantity = (this.stockQuantity - quantity);
    }

    private void validationStockQuantity(Integer stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("제품의 재고는 음수일 수 없습니다.");
        }
    }
}
