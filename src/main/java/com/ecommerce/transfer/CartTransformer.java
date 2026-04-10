package com.ecommerce.transfer;
import com.ecommerce.dtos.CartDto;
import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.entities.Cart;
import com.ecommerce.entities.OrderItem;
import com.ecommerce.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class CartTransformer implements Transformer<Cart,CartDto>{
    private final CartItemTransformer cartItemTransformer;
    private final UserTransformer userTransformer;
    public Cart toEntity(CartDto cartDto){
        Cart cart = new Cart();
        cart.setCartId(cartDto.getCartId());
        cart.setCreatedAt(cartDto.getCreatedAt());
        cart.setUser(userTransformer.toEntity(cartDto.getUserDto()));
        cart.setCartItems(cart.getCartItems().stream().collect(Collectors.toList()));
        return cart;
    }
    @Override
    public Cart toUpdate(Cart entity, CartDto dto) {
        return null;
    }
    @Override
    public List<CartDto> toDtoList(List<Cart> entity) {
        return entity.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    public CartDto toDto(Cart cart){
        CartDto cartDto = new CartDto();
        cartDto.setCartId(cart.getCartId());
        cartDto.setCreatedAt(cart.getCreatedAt());
        cartDto.setUserDto(userTransformer.toDto(cart.getUser()));
        cartDto.setCartItemsDto(cartItemTransformer.toDtoList(cart.getCartItems().stream().collect(Collectors.toList())));
        return cartDto;
    }


}
