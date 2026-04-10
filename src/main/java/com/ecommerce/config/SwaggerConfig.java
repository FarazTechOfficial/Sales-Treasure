package com.ecommerce.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "E-Commerce : APIS",
                description = "This is backend project",
                summary = "Ecommerce is shopping based project.",
                version = "Api/V1",
                termsOfService = "https://example.com/terms",
                contact = @Contact(
                        name = "Faraz Ahmed",
                        email = "kkfarazahmed@gmail.com",
                        url = "https://portfolio-faraz-chi.vercel.app/"
                ),
                license = @License(name = "Faraz License")
        ),
        servers = {
                @Server(description = "local", url = "http://localhost:9090")
        },
        // Enable security for protected endpoints
        security = @SecurityRequirement(name = "jwtAuthorization")
)
@SecurityScheme(
        name = "jwtAuthorization",
        description = "JWT auth description",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class SwaggerConfig {
}