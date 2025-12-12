package com.example.barber.security.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Barber API",
                version = "v1",
                description = "API de Barbería con JWT"
        ),
        security = {
                @SecurityRequirement(name = "bearerAuth")
        }
)
@SecurityScheme(
        name = "bearerAuth",                 // Nombre que aparecerá en Swagger
        description = "Autenticación JWT",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",                   // En Swagger agregará 'Bearer ' automáticamente
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
    // No necesita código dentro; las anotaciones hacen el trabajo
}
