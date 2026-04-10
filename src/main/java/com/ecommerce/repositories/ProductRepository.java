package com.ecommerce.repositories;
import com.ecommerce.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,String> {
    List<Product> findByTitleContaining(String productTitle);
    Page findByLive(boolean status, PageRequest pageable);
}
