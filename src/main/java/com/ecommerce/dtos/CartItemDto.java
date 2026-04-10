package com.ecommerce.dtos;
import com.ecommerce.entities.Cart;
import com.ecommerce.entities.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemDto {
    @NotNull
    private String cartItemId;
    @NotNull @Min(0)
    private int quantity;
    @NotNull @Min(0)
    private int totalPrice;
    private ProductDto product;
    private CartDto cartDto;
}
