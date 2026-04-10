package com.ecommerce.dtos;
import com.ecommerce.entities.CartItem;
import com.ecommerce.entities.User;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartDto {
    @NotNull
    private String cartId;
    @NotNull
    private Date createdAt;
    private UserDto userDto;
    private List<CartItemDto> cartItemsDto = new ArrayList<>();


}
