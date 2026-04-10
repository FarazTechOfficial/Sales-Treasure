package com.ecommerce.transfer;

import com.ecommerce.dtos.CartItemDto;
import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.entities.CartItem;
import com.ecommerce.entities.OrderItem;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class CartItemTransformer implements Transformer<CartItem,CartItemDto> {

    private final ProductTransformer productTransformer;
    public CartItem toEntity(CartItemDto cartItemDto){
        CartItem cartItem = new CartItem();
        cartItem.setCartItemId(cartItemDto.getCartItemId());
        cartItem.setQuantity(cartItemDto.getQuantity());
        cartItem.setTotalPrice(cartItemDto.getTotalPrice());
        cartItem.setProduct(productTransformer.toEntity(cartItemDto.getProduct()));
       // cartItem.setCart(cartTransformer.toEntity(cartItemDto.getCartDto()));
        return cartItem;
    }

    @Override
    public CartItem toUpdate(CartItem entity, CartItemDto dto) {
        return null;
    }

    @Override
    public List<CartItemDto> toDtoList(List<CartItem> entity) {
        return entity.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    public CartItemDto toDto(CartItem cartItem){
        CartItemDto cartItemDto = new CartItemDto();
        cartItemDto.setCartItemId(cartItem.getCartItemId());
        cartItemDto.setQuantity(cartItem.getQuantity());
        cartItemDto.setTotalPrice(cartItem.getTotalPrice());
        cartItemDto.setProduct(productTransformer.toDto(cartItem.getProduct()));
        cartItemDto.setCartDto(cartItemDto.getCartDto());
        return cartItemDto;
    }
}
