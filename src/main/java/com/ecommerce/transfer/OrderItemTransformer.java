package com.ecommerce.transfer;

import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.entities.OrderItem;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class OrderItemTransformer implements Transformer<OrderItem,OrderItemDto> {

    private final ProductTransformer productTransformer;
    public OrderItem toEntity(OrderItemDto orderItemDto){
        OrderItem orderItem = new OrderItem();
        orderItem.setOrderItemId(orderItemDto.getOrderItemId());
        orderItem.setQuantity(orderItemDto.getQuantity());
        orderItem.setTotalPrice(orderItemDto.getTotalPrice());
        orderItem.setProduct(productTransformer.toEntity(orderItemDto.getProductDto()));
        return orderItem;
    }

    @Override
    public OrderItem toUpdate(OrderItem entity, OrderItemDto dto) {
        return null;
    }

    @Override
    public List<OrderItemDto> toDtoList(List<OrderItem> entity) {
        return entity.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return dto.stream().map(this::toEntity).collect(Collectors.toList());
    }
    public OrderItemDto toDto(OrderItem orderItem){
        OrderItemDto orderItemDto = new OrderItemDto();
        orderItemDto.setOrderItemId(orderItem.getOrderItemId());
        orderItemDto.setQuantity(orderItem.getQuantity());
        orderItemDto.setTotalPrice(orderItem.getTotalPrice());
        orderItemDto.setProductDto(productTransformer.toDto(orderItem.getProduct()));
        return orderItemDto;

    }
}
