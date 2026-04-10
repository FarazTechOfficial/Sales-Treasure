package com.ecommerce.controller;

import com.ecommerce.dtos.OrderDto;
import com.ecommerce.entities.Order;
import com.ecommerce.payloads.ApiResponseMessage;
import com.ecommerce.payloads.CreateOrderRequest;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.services.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping("/createOrder")
    public ResponseEntity<ApiResponseMessage> createOrder(@RequestBody CreateOrderRequest request) {
        OrderDto order = orderService.createOrder(request);
        ApiResponseMessage responseMessage = ApiResponseMessage.builder()
                .message("Order created successfully!!")
                .status(HttpStatus.CREATED)
                .success(true)
                .data(order)
                .build();

        return new ResponseEntity<>(responseMessage, HttpStatus.CREATED);
    }
    @GetMapping("/getAllOrders")
    public ResponseEntity getAllOrders(
            @RequestParam (value="pageSize", defaultValue="10", required = false) int pageSize,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "sortDir",defaultValue = "desc",required = false) String sortDir,
            @RequestParam(value = "sortBy", defaultValue = "orderStatus",required = false) String sortedBy
            ){
        PageableResponse<OrderDto> response = orderService.getAll(pageSize, pageNo, sortDir, sortedBy);
        return new ResponseEntity(response,HttpStatus.OK);
    }
    @GetMapping("/ordersByUserId/{userId}")
    public ResponseEntity getOrdersByUserId(@PathVariable String userId){
        List<OrderDto> ordersByUserId = orderService.getOrdersByUserId(userId);
        return new ResponseEntity(ordersByUserId,HttpStatus.OK);
    }
    @PutMapping("/{orderId}")
    public ResponseEntity updateOrder(@PathVariable String orderId, @RequestBody OrderDto orderDto){
        OrderDto updateOrder = orderService.updateOrder(orderId, orderDto);
        ApiResponseMessage.builder()
                .message("Updated Successfully")
                .status(HttpStatus.OK)
                .data(updateOrder)
                .success(true)
                .build();
        return  new ResponseEntity<>(updateOrder,HttpStatus.OK);
    }
}
