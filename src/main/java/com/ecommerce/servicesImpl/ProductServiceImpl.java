package com.ecommerce.servicesImpl;
import com.ecommerce.dtos.CategoryDto;
import com.ecommerce.dtos.ProductDto;
import com.ecommerce.entities.Category;
import com.ecommerce.entities.Product;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.helper.Helper;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.repositories.CategoryRepository;
import com.ecommerce.repositories.ProductRepository;
import com.ecommerce.services.ProductService;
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
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryTransformer categoryTransformer;
    private final ProductTransformer productTransformer;

    private final CategoryRepository categoryRepository;
    public ProductServiceImpl(ProductRepository productRepository, CategoryTransformer categoryTransformer, ProductTransformer productTransformer, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryTransformer = categoryTransformer;
        this.productTransformer = productTransformer;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductDto save(ProductDto productDto) {
        Product product = productTransformer.toEntity(productDto);
        product.setProductId(UUID.randomUUID().toString());
        Product save = productRepository.save(product);
        return productTransformer.toDto(save);
    }

    @Override
    public PageableResponse<ProductDto> getAll(int pageSize, int pageNo, String sortDir, String sortedBy) {
        Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortedBy).descending()) : (Sort.by(sortedBy).ascending());
        PageRequest pageRequest = PageRequest.of(pageNo, pageSize, sort);
        Page<Product> all = productRepository.findAll(pageRequest);
        return Helper.getPageableResponse(all,new ProductTransformer());
    }


    @Override
    public ProductDto getById(String productId) {
        return productTransformer.toDto(productRepository.findById(productId).orElseThrow(
                ()-> new ResourceNotFoundException("Product Not Found")));
    }
    @Override
    public List<ProductDto> getBySubName(String productTitle) {
        return productTransformer.toDtoList(productRepository.findByTitleContaining(productTitle));
    }
    @Override
    public ProductDto update(String id, ProductDto productDto) {
        Product product = productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Product Not Found!"));
        productTransformer.toUpdate(product, productDto);
        Product save = productRepository.save(product);
        return productTransformer.toDto(save);
    }

    @Override
    public void delete(String productId,String path) throws IOException {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product already does Not Exist!!"));
        String finalPath = path + File.separator + product.getProductImageName();
        Files.deleteIfExists(Path.of(finalPath));
        productRepository.deleteById(productId);
    }

    @Override
    public PageableResponse<ProductDto> findAllLiveProducts(int pageSize, int pageNo, String sortedDir, String sortedBy) {
        Sort sort = (sortedDir.equalsIgnoreCase("des")) ? (Sort.by(sortedBy).descending()) : (Sort.by(sortedBy)).ascending();
       PageRequest pageRequest = PageRequest.of(pageNo,pageSize , sort);
        Page byLive = productRepository.findByLive(true, pageRequest);
        return Helper.getPageableResponse(byLive,new ProductTransformer());
    }

    @Override
    public ProductDto createProductByCategory(String categoryId, ProductDto productDto) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category Not Found"));
        Product product = productTransformer.toEntity(productDto);
        product.setCategory(category);
        product.setProductId(UUID.randomUUID().toString());
        Product savedProduct = productRepository.save(product);
        return productTransformer.toDto(savedProduct);
    }

    @Override
    public ProductDto updateProductByCategory(String categoryId, String productId, ProductDto productDto) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category Does Not Exist"));
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product Does Not Exist"));

        Product productUpdated = productTransformer.toUpdate(product, productDto);
        productRepository.save(productUpdated);
        return productTransformer.toDto(productUpdated);
    }


}
