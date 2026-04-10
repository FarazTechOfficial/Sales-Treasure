package com.ecommerce.services;
import com.ecommerce.dtos.ProductDto;
import com.ecommerce.entities.Product;
import com.ecommerce.payloads.PageableResponse;
import java.io.IOException;
import java.util.List;

public interface ProductService{

    ProductDto save(ProductDto productDto);
    PageableResponse<ProductDto> getAll(int pageSize, int pageNo, String sortDir, String sortedBy);//pagination
    ProductDto getById(String productId);
    List<ProductDto> getBySubName(String productTitle);
    ProductDto update(String productId, ProductDto productDto);
    void delete(String productId,String path) throws IOException;
    PageableResponse<ProductDto> findAllLiveProducts(int pageSize, int pageNo, String sortDir, String sortedBy);
    ProductDto createProductByCategory(String categoryId, ProductDto productDto);
    ProductDto updateProductByCategory(String categoryId, String productId,ProductDto productDto);

}
