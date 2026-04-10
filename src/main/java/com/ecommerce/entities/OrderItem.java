package com.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItem {
    @Id
    private String orderItemId;
    @Column(name = "orderItemQuantity")
    private int quantity;
    @Column(name = "orderItemTotalPrice")
    private int totalPrice;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;
    @PrePersist
    public void generateId() {
        if (this.orderItemId == null) {
            this.orderItemId = UUID.randomUUID().toString();
        }
        }
}
