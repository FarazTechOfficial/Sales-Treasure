package com.ecommerce.services;

import com.ecommerce.dtos.CartDto;
import com.ecommerce.payloads.AddItemRequest;

import java.util.List;

public interface CartServices {

    CartDto addItemToCart(String userId, AddItemRequest request);
    CartDto getItemsByCart(String cartId);
    void deleteAllItemsByCart(String cartId);
}
