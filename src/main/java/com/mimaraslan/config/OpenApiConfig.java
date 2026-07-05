package com.mimaraslan.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bankBackendOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Bank Backend API")
                        .description("Account CRUD REST API")
                        .version("1.0.0"));
    }
}
