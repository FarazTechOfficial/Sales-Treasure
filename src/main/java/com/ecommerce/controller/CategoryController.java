package com.ecommerce.controller;

import com.ecommerce.dtos.CategoryDto;
import com.ecommerce.dtos.ProductDto;
import com.ecommerce.entities.Product;
import com.ecommerce.payloads.ApiResponseMessage;
import com.ecommerce.payloads.ImageResponse;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.services.CategoryService;
import com.ecommerce.services.FileService;
import com.ecommerce.services.ProductService;
import jakarta.servlet.ServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;
    private final ProductService productService;
    private final FileService fileService;
    @Value("${category.profile.image.path}")
    private String imagePath;

    public CategoryController(CategoryService categoryService, ProductService productService, FileService fileService) {
        this.categoryService = categoryService;
        this.productService = productService;
        this.fileService = fileService;
    }
    @PostMapping()
    public ResponseEntity<ApiResponseMessage> save(@Valid @RequestBody CategoryDto CategoryDto){
        CategoryDto save = categoryService.create(CategoryDto);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Category Created Successfully!")
                .data(save)
                .status(HttpStatus.CREATED)
                .success(true)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.CREATED);
    }
    @PutMapping("/{categoryId}")
    public ResponseEntity<ApiResponseMessage> update( @PathVariable  String categoryId,@RequestBody CategoryDto categoryDto){
        CategoryDto update = categoryService.update(categoryId, categoryDto);
        ApiResponseMessage apiResponseMessage= ApiResponseMessage.builder()
                .message("Category Updated Successfully!!")
                .data(update)
                .success(true)
                .status(HttpStatus.OK)
                .build();
        return  new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @GetMapping("/{categoryId}")
    public ResponseEntity getById(@PathVariable String categoryId){
        CategoryDto byId = categoryService.getById(categoryId);
        return new ResponseEntity(byId,HttpStatus.OK);
    }
    @GetMapping("/getBySubName/{categoryTitle}")
    public ResponseEntity getBySubName(@PathVariable String categoryTitle){
        List<CategoryDto> bySubName = categoryService.getByTitle(categoryTitle);
        return new ResponseEntity(bySubName,HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity getAll(
            @RequestParam (value="pageSize", defaultValue="10", required = false) int pageSize,
            @RequestParam (value = "pageNo", defaultValue = "0", required = false)int pageNo,
            @RequestParam(value = "sortDir", defaultValue = "dec", required = false) String sortDir,
            @RequestParam(value = "sortedBy", defaultValue = "title", required = false) String sortedBy
    ){
        PageableResponse<CategoryDto> category = categoryService.getAll(pageSize, pageNo, sortDir, sortedBy);
        return new ResponseEntity<>(category,HttpStatus.OK);
    }
    @PostMapping("/upload/{categoryId}")
    public ResponseEntity<ImageResponse> upload(
            @PathVariable String categoryId,
            @RequestParam("categoryImage") MultipartFile multipartFile
    ) throws IOException {
        String uploadFile = fileService.uploadFile(multipartFile, imagePath);
        CategoryDto CategoryDto = categoryService.getById(categoryId);
        CategoryDto.setCoverImage(uploadFile);
        categoryService.update(categoryId,CategoryDto);
        ImageResponse imageResponse = ImageResponse.builder()
                .imageName(uploadFile)
                .status(HttpStatus.OK)
                .success(true)
                .message("Image Uploaded SuccessFully")
                .build();
        return new ResponseEntity<>(imageResponse,HttpStatus.OK);
    }
    @GetMapping("/serveImage/{categoryId}")
    public void serveImage(@PathVariable String categoryId, ServletResponse servletResponse) throws IOException {
        CategoryDto byId = categoryService.getById(categoryId);
        String categoryImageName = byId.getCoverImage();
        InputStream inputStream = fileService.serveImage(imagePath, categoryImageName);
        servletResponse.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(inputStream, servletResponse.getOutputStream());
    }
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<ApiResponseMessage> delete(@PathVariable String categoryId) throws IOException {
        categoryService.delete(categoryId,imagePath);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Image Deleted Successfully!!")
                .success(true)
                .status(HttpStatus.OK)
                .data(null).build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @PostMapping("/addProduct/{categoryId}")
    public ResponseEntity<ApiResponseMessage> addProduct(@PathVariable String categoryId, @RequestBody ProductDto product) {
        ProductDto savedProducts = productService.createProductByCategory(categoryId,product);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Product Added Successfully!!")
                .success(true)
                .status(HttpStatus.OK)
                .data(savedProducts)
                .build();

        return new ResponseEntity<>(apiResponseMessage, HttpStatus.OK);
    }

    @PutMapping("/{categoryId}/product/{productId}")
    public ResponseEntity<ApiResponseMessage> updateProductFromCategory(
            @PathVariable String categoryId, @PathVariable String productId, @RequestBody ProductDto productDto){
        ProductDto productDtoReturn = productService.updateProductByCategory(categoryId, productId, productDto);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Product Updated Successfully!!")
                .data(productDtoReturn)
                .success(true)
                .status(HttpStatus.CREATED)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }



}
