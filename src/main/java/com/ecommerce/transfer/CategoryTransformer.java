package com.ecommerce.transfer;

import com.ecommerce.dtos.CategoryDto;
import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.entities.Category;
import com.ecommerce.entities.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryTransformer implements Transformer<Category,CategoryDto>{

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    @Override
    public CategoryDto toDto(Category entity) {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setCategoryId(entity.getCategoryId());
        categoryDto.setDescription(entity.getDescription());
        categoryDto.setTitle(entity.getTitle());
        categoryDto.setCoverImage(entity.getCoverImage());

        return categoryDto;
    }

    public Category toEntity(CategoryDto categoryDto){
        Category category = new Category();
        category.setCategoryId(categoryDto.getCategoryId());
        category.setDescription(categoryDto.getDescription());
        category.setTitle(categoryDto.getTitle());
        category.setCoverImage(categoryDto.getCoverImage());
    return category;
    }

    @Override
    public Category toUpdate(Category entity, CategoryDto dto)
    {
        if(dto.getCategoryId()!=null){
            entity.setCategoryId(dto.getCategoryId());
        }
        if(dto.getTitle()!=null){
            entity.setTitle(dto.getTitle());
        }
        if (dto.getDescription()!=null){
            entity.setDescription(dto.getDescription());
        }
        if(dto.getCoverImage()!=null){
            entity.setCoverImage(dto.getCoverImage());
        }
        return entity;
    }

    @Override
    public List<CategoryDto> toDtoList(List<Category> entity) {
        return entity.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

    }

}
