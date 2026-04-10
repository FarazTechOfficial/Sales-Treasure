package com.ecommerce.dtos;
import com.ecommerce.entities.Category;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private String productId;
    @NotNull
    private String title;
    private String description;
    @NotNull @Min(0)
    private int price;
    private int discountedPrice;
    @NotNull @Min(0)
    private int quantity;
    private Date addedDate;
    private Boolean live;
    @NotNull
    private Boolean stock;
    @NotNull
    private String productImageName;
    private CategoryDto categoryDto;

}
