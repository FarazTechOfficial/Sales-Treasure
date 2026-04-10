package com.ecommerce.repositories;
import com.ecommerce.entities.Cart;
import com.ecommerce.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface CartItemRepository extends JpaRepository<CartItem,String> {

   void deleteByCart(Cart cart);

}
