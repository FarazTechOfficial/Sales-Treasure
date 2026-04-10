package com.ecommerce.payloads;
import lombok.*;
import org.springframework.http.HttpStatus;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ImageResponse {
    private String message;
    private HttpStatus status;
    private boolean success;
    private String imageName;
}
