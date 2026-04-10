package com.ecommerce.servicesImpl;

import com.ecommerce.dtos.CategoryDto;
import com.ecommerce.entities.Category;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.helper.Helper;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.repositories.CategoryRepository;
import com.ecommerce.repositories.ProductRepository;
import com.ecommerce.services.CategoryService;
import com.ecommerce.transfer.CategoryTransformer;
import com.ecommerce.transfer.ProductTransformer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository ;
    private final ProductRepository productRepository;
    private final ProductTransformer productTransformer;
    private  final CategoryTransformer categoryTransformer;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ProductRepository productRepository, ProductTransformer productTransformer, CategoryTransformer categoryTransformer) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.productTransformer = productTransformer;
        this.categoryTransformer = categoryTransformer;
    }

    @Override
    public CategoryDto create(CategoryDto categoryDto) {
        Category category = categoryTransformer.toEntity(categoryDto);
        String categoryId = UUID.randomUUID().toString();
        category.setCategoryId(categoryId);
        Category save = categoryRepository.save(category);
        return categoryTransformer.toDto(save);
    }

    @Override
    public PageableResponse<CategoryDto> getAll(int pageSize, int pageNo, String sortedDir, String sortedBy) {
        Sort sort = (sortedDir.equalsIgnoreCase("dsc")) ? (Sort.by(sortedBy).descending()) : (Sort.by(sortedBy).ascending());
        PageRequest pageRequest = PageRequest.of(pageNo, pageSize, sort);
        Page<Category> categories = categoryRepository.findAll(pageRequest);
        return Helper.getPageableResponse(categories,new CategoryTransformer());
    }

    @Override
    public CategoryDto getById(String categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category Not Found!"));
        return categoryTransformer.toDto(category);
    }

    @Override
    public List<CategoryDto> getByTitle(String categoryTitle) {
        List<Category> byTitleContaining = categoryRepository.findByTitleContaining(categoryTitle);
        List<CategoryDto> categoryDtos = categoryTransformer.toDtoList(byTitleContaining);
        return categoryDtos ;
    }

    @Override
    public CategoryDto update(String categoryId, CategoryDto categoryDto) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category Not Found!"));
        categoryTransformer.toUpdate(category,categoryDto);
        Category save = categoryRepository.save(category);
        return categoryTransformer.toDto(save);
    }

    @Override
    public void delete(String categoryId, String path) throws IOException {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category Already Does Not Exists!"));
        String finalPath = path + File.separator + category.getCoverImage();
        categoryRepository.deleteById(categoryId);
        Files.delete(Path.of(finalPath));
    }


}
