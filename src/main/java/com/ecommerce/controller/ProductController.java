package com.ecommerce.controller;

import com.ecommerce.dtos.ProductDto;
import com.ecommerce.payloads.ApiResponseMessage;
import com.ecommerce.payloads.ImageResponse;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.repositories.ProductRepository;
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
@RequestMapping("/products")
public class ProductController{
    private final ProductService productService;
    private final FileService fileService;
    @Value("${product.profile.image.path}")
    private String imagePath;
    private final ProductRepository productRepository;
    public ProductController(ProductService productService, FileService fileService, ProductRepository productRepository) {
        this.productService = productService;
        this.fileService = fileService;
        this.productRepository = productRepository;
    }
    @PostMapping()
    public ResponseEntity<ApiResponseMessage> save(@Valid @RequestBody ProductDto productDto){
        ProductDto save = productService.save(productDto);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Product Created Successfully!")
                .data(save)
                .status(HttpStatus.CREATED)
                .success(true)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.CREATED);
    }
    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponseMessage> update( @PathVariable  String productId,@RequestBody ProductDto productDto){
        ProductDto update = productService.update(productId, productDto);
        ApiResponseMessage apiResponseMessage= ApiResponseMessage.builder()
                .message("Product Updated Successfully!!")
                .data(update)
                .success(true)
                .status(HttpStatus.OK)
                .build();
        return  new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @GetMapping("/{productId}")
    public ResponseEntity getById(@PathVariable String productId){
        ProductDto byId = productService.getById(productId);
        return new ResponseEntity(byId,HttpStatus.OK);
    }
    @GetMapping("/getBySubName/{productTitle}")
    public ResponseEntity getBySubName(@PathVariable String productTitle){
        List<ProductDto> bySubName = productService.getBySubName(productTitle);
        return new ResponseEntity(bySubName,HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity getAll(
            @RequestParam (value="pageSize", defaultValue="10", required = false) int pageSize,
            @RequestParam (value = "pageNo", defaultValue = "0", required = false)int pageNo,
            @RequestParam(value = "sortDir", defaultValue = "dec", required = false) String sortDir,
            @RequestParam(value = "sortedBy", defaultValue = "title", required = false) String sortedBy
            ){
        PageableResponse<ProductDto> products = productService.getAll(pageSize, pageNo, sortDir, sortedBy);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
    @GetMapping("/upload/{productId}")
    public ResponseEntity<ImageResponse> upload(
            @PathVariable String productId,
            @RequestParam("productImage") MultipartFile multipartFile
            ) throws IOException {
        String uploadFile = fileService.uploadFile(multipartFile, imagePath);
        ProductDto productDto = productService.getById(productId);
        productDto.setProductImageName(uploadFile);
        productService.update(productId,productDto);
        ImageResponse imageResponse = ImageResponse.builder()
                .imageName(uploadFile)
                .status(HttpStatus.OK)
                .success(true)
                .message("Image Uploaded SuccessFully")
                .build();
        return new ResponseEntity<>(imageResponse,HttpStatus.OK);
    }
    @GetMapping("/serveImage/{productId}")
    public void serveImage(@PathVariable String productId, ServletResponse servletResponse) throws IOException {
        ProductDto byId = productService.getById(productId);
        String productImageName = byId.getProductImageName();
        InputStream inputStream = fileService.serveImage(imagePath, productImageName);
        servletResponse.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(inputStream, servletResponse.getOutputStream());
    }
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponseMessage> delete(@PathVariable String productId) throws IOException {
        productService.delete(productId,imagePath);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Image Deleted Successfully!!")
                .success(true)
                .status(HttpStatus.OK)
                .data(null).build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @GetMapping("/getAllLiveProducts")
    public ResponseEntity getLiveProducts(
            @RequestParam (value="pageSize", defaultValue="10", required = false) int pageSize,
            @RequestParam (value = "pageNo", defaultValue = "0", required = false)int pageNo,
            @RequestParam(value = "sortDir", defaultValue = "dec", required = false) String sortDir,
            @RequestParam(value = "sortedBy", defaultValue = "title", required = false) String sortedBy
    ){
        PageableResponse<ProductDto> allLiveProducts = productService.findAllLiveProducts(pageSize, pageNo, sortDir, sortedBy);
        return new ResponseEntity(allLiveProducts,HttpStatus.OK);
    }


}
