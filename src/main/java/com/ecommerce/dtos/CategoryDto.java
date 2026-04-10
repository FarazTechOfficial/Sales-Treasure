package com.ecommerce.dtos;
import com.ecommerce.entities.Product;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {

    private String categoryId;
    @NotNull @Size(max = 20)
    private String title;
    private String description;
    @NotNull
    private String coverImage;
}
