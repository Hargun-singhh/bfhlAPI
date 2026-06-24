package com.hargun.bfhl.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bfhlOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BFHL REST API")
                        .description("Spring Boot 3 REST API for data classification and processing")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Hargun Singh")
                                .email("your_email@example.com")));
    }
}
