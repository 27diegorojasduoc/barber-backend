package com.example.barber; // ¡Ajustado a tu paquete!

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
public class SwaggerConfig {

    @Bean
    public Docket api() {
        return new Docket(DocumentationType.SWAGGER_2)
                .select()
                // Buscamos los controladores en tu paquete principal
                .apis(RequestHandlerSelectors.basePackage("com.example.barber"))
                .paths(PathSelectors.any())
                .build();
    }
}
