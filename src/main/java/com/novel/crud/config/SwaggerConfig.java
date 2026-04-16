package com.novel.crud.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Novel CRUD API")
                        .description("REST API for managing a collection of novels. " +
                                "Provides complete CRUD operations for novel management including " +
                                "create, read, update, and delete operations with search capabilities.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Developer")
                                .email("developer@novelapp.com")
                                .url("https://novelapp.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT"))
                );
    }
}
