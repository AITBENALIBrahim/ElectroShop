package com.example.ElectroShop.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "shop_order")
@Data
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private int quantity;
    private double totalPrice;
    private String status;

    public Order(Long productId, int quantity, double totalPrice, String status) {
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = quantity;
        this.status = status;
    }
}
