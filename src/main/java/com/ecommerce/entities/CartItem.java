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
public class CartItem {
    @Id
    private String cartItemId;
    @Column(name = "CartItemQuantity")
    private int quantity;
    @Column(name = "cartItemTotalPrice")
    private int totalPrice;
    @OneToOne
    @JoinColumn(name = "product_id")
    private Product product;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id")
    private Cart cart;
    @PrePersist
    public void generateId() {
        if (this.cartItemId == null) {
            this.cartItemId = UUID.randomUUID().toString();
        }
    }
}
