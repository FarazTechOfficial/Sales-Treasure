package com.ecommerce.controller;

import com.ecommerce.dtos.CartDto;
import com.ecommerce.dtos.CartItemDto;
import com.ecommerce.payloads.AddItemRequest;
import com.ecommerce.payloads.ApiResponseMessage;
import com.ecommerce.services.CartServices;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
@AllArgsConstructor
public class CartController {

    private final CartServices cartServices;

    @PostMapping("/{userId}")
    public ResponseEntity<CartDto> addItems(
            @PathVariable String userId,
            @RequestBody AddItemRequest request
            ) {
        CartDto cartDto = cartServices.addItemToCart(userId, request);

        return new ResponseEntity<>(cartDto, HttpStatus.CREATED);
    }
    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponseMessage> deleteCart(
            @PathVariable String cartId) {
        cartServices.deleteAllItemsByCart(cartId);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .data(null)
                .message("Cart Deleted Successfully")
                .success(true)
                .status(HttpStatus.OK)
                .build();
        return new ResponseEntity<>(apiResponseMessage, HttpStatus.CREATED);
    }

    @GetMapping("/getAllItemsByCart/{cartId}")
    public ResponseEntity<CartDto> getItemsByCart(@PathVariable String cartId){
        CartDto itemsByCart = cartServices.getItemsByCart(cartId);
        return new ResponseEntity(itemsByCart, HttpStatus.OK);
    }
}


