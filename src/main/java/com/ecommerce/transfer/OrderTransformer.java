package com.ecommerce.transfer;

import com.ecommerce.dtos.OrderDto;
import com.ecommerce.dtos.OrderDto;
import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.entities.Order;
import com.ecommerce.entities.OrderItem;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor

public class OrderTransformer implements Transformer<Order,OrderDto>{
    private final UserTransformer userTransformer;
    private final OrderItemTransformer orderItemTransformer;

    public Order toEntity(OrderDto orderDto){
        Order order = new Order();
        order.setOrderId(orderDto.getOrderId());
        order.setOrderAmount(orderDto.getOrderAmount());
        order.setOrderedDate(orderDto.getOrderedDate());
        order.setOrderStatus(orderDto.getOrderStatus());
        order.setBillingName(orderDto.getBillingName());
        order.setBillingAddress(orderDto.getBillingAddress());
        order.setBillingPhone(orderDto.getBillingPhone());
        order.setDeliveredDate(orderDto.getDeliveredDate());
        order.setPaymentStatus(orderDto.getPaymentStatus());
        order.setUser(userTransformer.toEntity(orderDto.getUserDto()));
        order.setOrderItems(orderItemTransformer.toEntityList(orderDto.getOrderItemDto()));
        return  order;
    }

    @Override
    public Order toUpdate(Order entity, OrderDto dto) {
        if (dto.getOrderAmount() != 0) {
            entity.setOrderAmount(dto.getOrderAmount());
        }
        if (dto.getOrderedDate() != null){
            entity.setOrderedDate(dto.getOrderedDate());
        }
        if (dto.getUserDto() != null){
            entity.setUser(userTransformer.toEntity(dto.getUserDto()));
        }
        if (dto.getOrderId()!=null){
            entity.setOrderId(dto.getOrderId());
        }
        if (dto.getOrderItemDto()!=null){
            entity.setOrderItems(orderItemTransformer.toEntityList(dto.getOrderItemDto()));
        }
        if (dto.getOrderStatus()!=null){
            entity.setOrderStatus(dto.getOrderStatus());
        }
        if (dto.getBillingAddress()!=null){
            entity.setBillingAddress(dto.getBillingAddress());
        }
        if (dto.getBillingName()!=null){
            entity.setBillingName(dto.getBillingName());
        }
        if (dto.getBillingPhone()!=null){
            entity.setBillingPhone(dto.getBillingPhone());
        }
        if (dto.getDeliveredDate()!=null){
            entity.setDeliveredDate(dto.getDeliveredDate());
        }
        if (dto.getPaymentStatus()!=null){
            entity.setPaymentStatus(dto.getPaymentStatus());

    }
        return entity;
    }

    @Override
    public List<OrderDto> toDtoList(List<Order> entity) {

        return entity.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    public OrderDto toDto(Order order){
        OrderDto orderDto = new OrderDto();
        orderDto.setOrderId(order.getOrderId());
        orderDto.setOrderAmount(order.getOrderAmount());
        orderDto.setOrderedDate(order.getOrderedDate());
        orderDto.setOrderStatus(order.getOrderStatus());
        orderDto.setBillingName(order.getBillingName());
        orderDto.setBillingAddress(order.getBillingAddress());
        orderDto.setBillingPhone(order.getBillingPhone());
        orderDto.setDeliveredDate(order.getDeliveredDate());
        orderDto.setPaymentStatus(order.getPaymentStatus());
        orderDto.setUserDto(userTransformer.toDto(order.getUser()));
        orderDto.setOrderItemDto(orderItemTransformer.toDtoList(order.getOrderItems()));
        return  orderDto;   
    }
}
