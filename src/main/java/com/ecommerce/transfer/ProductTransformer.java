package com.ecommerce.transfer;

import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.dtos.ProductDto;
import com.ecommerce.entities.OrderItem;
import com.ecommerce.entities.Product;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductTransformer implements Transformer<Product,ProductDto>{
    public Product toEntity(ProductDto productDto){
        Product product = new Product();
        product.setProductId(productDto.getProductId());
        product.setDescription(productDto.getDescription());
        product.setProductImageName(productDto.getProductImageName());
        product.setAddedDate(productDto.getAddedDate());
        product.setPrice(productDto.getPrice());
        product.setLive(productDto.getLive());
        product.setAddedDate(new Date());
        product.setDiscountedPrice(productDto.getDiscountedPrice());
        product.setQuantity(productDto.getQuantity());
        product.setStock(productDto.getStock());
        product.setTitle(productDto.getTitle());
        return product;
    }

    @Override
    public Product toUpdate(Product entity, ProductDto dto) {
        if (dto.getProductId() != null) {
            entity.setProductId(dto.getProductId());
        }
        if (dto.getTitle() != null){
            entity.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null){
            entity.setDescription(dto.getDescription());
        }
        if (dto.getPrice()!=0){
            entity.setPrice(dto.getPrice());
        }
        if (dto.getDiscountedPrice() != 0){
            entity.setDiscountedPrice(dto.getDiscountedPrice());
        }
        if (dto.getQuantity() != 0) {
            entity.setQuantity(dto.getQuantity());
        }
        if (dto.getAddedDate() != null){
            entity.setAddedDate(dto.getAddedDate());
        }
        if (dto.getProductImageName() != null){
            entity.setProductImageName(dto.getProductImageName());
        }
        if (dto.getLive() != null) {
            entity.setLive(dto.getLive());
        }
        if (dto.getStock() != null) {
            entity.setStock(dto.getStock());
        }

        return entity;
    }

    @Override
    public List<ProductDto> toDtoList(List<Product> entity) {
        return entity.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    public ProductDto toDto(Product product){
        ProductDto productDto = new ProductDto();
        productDto.setProductId(product.getProductId());
        productDto.setDescription(product.getDescription());
        productDto.setProductImageName(product.getProductImageName());
        productDto.setAddedDate(product.getAddedDate());
        productDto.setPrice(product.getPrice());
        productDto.setLive(product.getLive());
        productDto.setAddedDate(product.getAddedDate());
        productDto.setDiscountedPrice(product.getDiscountedPrice());
        productDto.setQuantity(product.getQuantity());
        productDto.setStock(product.getStock());
        productDto.setTitle(product.getTitle());
        return productDto;
    }
}
