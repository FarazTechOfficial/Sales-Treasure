package com.ecommerce.repositories;

import com.ecommerce.dtos.CategoryDto;
import com.ecommerce.entities.Category;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category,String> {
    List<Category> findByTitleContaining(String title);
}
