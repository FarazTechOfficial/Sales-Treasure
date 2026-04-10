package com.ecommerce.servicesImpl;

import com.ecommerce.dtos.OrderDto;
import com.ecommerce.entities.*;
import com.ecommerce.exception.BadApiException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.helper.Helper;
import com.ecommerce.payloads.CreateOrderRequest;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.repositories.CartRepository;
import com.ecommerce.repositories.OrderRepository;
import com.ecommerce.repositories.UserRepository;
import com.ecommerce.services.OrderService;
import com.ecommerce.transfer.OrderTransformer;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final OrderTransformer orderTransformer;


    @Override
    public OrderDto createOrder(CreateOrderRequest orderDto) {

        String userId = orderDto.getUserId();
        String cartId = orderDto.getCardId();

        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with given id!!"));
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart not found with given card id"));

        List<CartItem> cartItems = cart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new BadApiException("Invalid number of cart items");
        }

        Order order = Order.builder()
                .orderStatus(orderDto.getOrderStatus())
                .paymentStatus(orderDto.getPaymentStatus())
                .billingAddress(orderDto.getBillingAddress())
                .billingPhone(orderDto.getBillingPhone())
                .billingName(orderDto.getBillingName())
                .orderId(UUID.randomUUID().toString())
                .orderedDate(new Date())
                .deliveredDate(null)
                .user(user)
                .orderAmount(0)
                .build();


        AtomicReference<Integer> orderAmount = new AtomicReference<>(0);
        List<OrderItem> orderItems = cartItems.stream().map(cartItem -> {

            OrderItem orderItem = OrderItem.builder()
                    .quantity(cartItem.getQuantity())
                    .product(cartItem.getProduct())
                    .totalPrice(cartItem.getQuantity() * cartItem.getProduct().getDiscountedPrice())
                    .order(order)
                    .build();
            orderAmount.set(orderAmount.get() + orderItem.getTotalPrice());
            return orderItem;
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);
        order.setOrderAmount(orderAmount.get());

        cart.getCartItems().clear();
        cartRepository.save(cart);
        Order savedOrder = orderRepository.save(order);

        return orderTransformer.toDto(savedOrder);
    }

    @Override
    public PageableResponse<OrderDto> getAll(int pageSize, int pageNo, String sortDir, String sortBy) {
        Sort sort = (sortDir.equalsIgnoreCase("des")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
        PageRequest pageRequest = PageRequest.of(pageNo, pageSize, sort);
        Page<Order> data = orderRepository.findAll(pageRequest);
        return Helper.getPageableResponse(data, orderTransformer);
    }

    public List<OrderDto> getOrdersByUserId(String userId){
        User byId = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User Not Found!"));
        List<Order> orders = orderRepository.findAllByUser(byId);
        List<OrderDto> orderDtos = orderTransformer.toDtoList(orders);
        return orderDtos;
    }

    @Override
    public OrderDto updateOrder(String orderId, OrderDto orderDto) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order Not Found"));
        orderTransformer.toUpdate(order,orderDto);
        Order save = orderRepository.save(order);
        return orderTransformer.toDto(save);
    }

}
