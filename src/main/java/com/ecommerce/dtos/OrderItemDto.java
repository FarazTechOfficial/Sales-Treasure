package com.ecommerce.dtos;
import com.ecommerce.entities.Order;
import com.ecommerce.entities.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {
    @NotNull
    private String orderItemId;
    @Positive
    private int quantity;
    @Min(0)
    private int totalPrice;
    private ProductDto productDto;
    private OrderDto orderDto;

}
