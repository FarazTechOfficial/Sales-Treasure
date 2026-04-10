package com.ecommerce.services;

import com.ecommerce.dtos.OrderDto;
import com.ecommerce.entities.Order;
import com.ecommerce.payloads.CreateOrderRequest;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.payloads.PaginationResponse;

import java.util.List;

public interface OrderService {

    OrderDto createOrder(CreateOrderRequest orderDto);
    PageableResponse<OrderDto> getAll(int pageSize, int pageNo, String sortDir, String sortBy);
    List<OrderDto> getOrdersByUserId(String userId);
    OrderDto updateOrder(String orderId, OrderDto orderDto);
}
