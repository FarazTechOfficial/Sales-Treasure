package com.ecommerce.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="products")
public class Product {
    @Id
    private String productId;
    @Column(name = "productTitle")
    private String title;
    @Column(name = "productDescription")
    private String description;
    @Column(name = "productPrice")
    private int price;
    private int discountedPrice;
    @Column(name = "productQuantity")
    private int quantity;
    private Date addedDate;
    private Boolean live;
    @Column(name = "productStock")
    private Boolean stock;
    private String productImageName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private Category category;
}
