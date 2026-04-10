package com.ecommerce.servicesImpl;
import com.ecommerce.dtos.CartDto;
import com.ecommerce.entities.Cart;
import com.ecommerce.entities.CartItem;
import com.ecommerce.entities.Product;
import com.ecommerce.entities.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.payloads.AddItemRequest;
import com.ecommerce.repositories.CartItemRepository;
import com.ecommerce.repositories.CartRepository;
import com.ecommerce.repositories.ProductRepository;
import com.ecommerce.repositories.UserRepository;
import com.ecommerce.services.CartServices;
import com.ecommerce.transfer.CartTransformer;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CartServicesImpl implements CartServices {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CartTransformer cartTransformer;
    private final CartItemRepository cartItemRepository;
    @Override
    public CartDto addItemToCart(String userId, AddItemRequest request) {
        String productId = request.getProductId();
        int quantity = request.getQuantity();

        Product foundProduct = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product Not Found!!"));
        User foundUser = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User Not Found!!"));
        Cart cart = null;
        try {
            cart = cartRepository.findByUser(foundUser).get();
        } catch (Exception exception) {
            cart = new Cart();
            cart.setCartId(UUID.randomUUID().toString());
            cart.setCreatedAt(new Date());
            cart.setUser(foundUser);
        }
        AtomicReference<Boolean> update = new AtomicReference<>(false);
        List<CartItem> cartItems = cart.getCartItems();
        cartItems.stream()
                .map(cartItem -> {
                    if (cartItem.getProduct().getProductId().equals(productId)) {
                        int existingQuantity = cartItem.getQuantity();
                        int newQuantity = existingQuantity + quantity;
                        cartItem.setQuantity(newQuantity);
                        cartItem.setTotalPrice(newQuantity * cartItem.getProduct().getDiscountedPrice());
                        update.set(true);
                    }
                    return cartItem;
                }).collect(Collectors.toList());
        if(!update.get()){
            CartItem newCartItem = CartItem.builder()
                    .product(foundProduct)
                    .cart(cart)
                    .quantity(quantity)
                    .totalPrice(quantity * (foundProduct.getDiscountedPrice()))
                    .build();
            cart.getCartItems().add(newCartItem);
        }
        Cart savedCart = cartRepository.save(cart);
        return cartTransformer.toDto(savedCart);
    }
    @Transactional
    @Override
    public void deleteAllItemsByCart(String cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart Does Not Exist"));
        cartItemRepository.deleteByCart(cart);
    }
    @Override
    public CartDto getItemsByCart(String cartId) {
       Cart byId = cartRepository.findById(cartId).orElseThrow(()-> new ResourceNotFoundException("Cart Not Found"));
        /*List<String> cartItems = byId.getCartItems().stream().map(cartItem ->
                cartItem.getCartItemId())

                .collect(Collectors.toList());*/
        return cartTransformer.toDto(byId);
    }

}