package com.ecommerce.services;
import com.ecommerce.dtos.CategoryDto;
import com.ecommerce.dtos.ProductDto;
import com.ecommerce.entities.Product;
import com.ecommerce.payloads.PageableResponse;

import java.io.IOException;
import java.util.List;


public interface CategoryService {
    CategoryDto create(CategoryDto categoryDto);
    PageableResponse<CategoryDto> getAll(int pageSize, int pageNo, String sortedDir, String sortedBy);
    CategoryDto getById(String categoryId);
    List<CategoryDto> getByTitle(String categoryTitle);
    CategoryDto update(String categoryId, CategoryDto categoryDto);
    void delete(String categoryId,String path) throws IOException;
}
