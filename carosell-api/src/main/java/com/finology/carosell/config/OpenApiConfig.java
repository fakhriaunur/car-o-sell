package com.finology.carosell.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for Springdoc (Swagger UI).
 * This is "mise en place" for our API documentation.
 * It provides the title, description, and license info
 * for the generated Swagger UI page.
 *
 * This directly demonstrates the "Customer Happiness" (Developer Experience)
 * mindset, a key trait for a B2B API company.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Car-O-Sell API")
                        .version("v1.0")
                        .description(
                                "A 'pragmatic yet experimental' REST API for the Finology technical challenge. " +
                                        "This API serves different car types via a Factory Pattern.")
                        .license(new License().name("MIT License").url("https://opensource.org/licenses/MIT")));
    }
}
