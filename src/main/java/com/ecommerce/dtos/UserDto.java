package com.ecommerce.dtos;
import com.ecommerce.entities.Cart;
import com.ecommerce.validate.ImageNameValidate;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private String userId;//given string
    @NotNull @Size(max = 20)
    private String name;
    @NotNull @Email
    private String email;
    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[!@#$%^&*()_+=\\-{}|:;\"'<>,.?/]).{8,}$",
            message = "Password must be at least 8 characters long, contain one uppercase letter and one special character"
    )
    private String password;
    private String gender;
    private String about;

    @ImageNameValidate
    private String imageName;

    private CartDto cart;
}
