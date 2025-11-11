package com.finology.carosell.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Global CORS (Cross-Origin Resource Sharing) configuration for the API.
 * This is the "fix" that allows our carosell-web (on a different port)
 * to call our carosell-api (on port 8080).
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/v1/cars/**") // Apply this to all our API endpoints
                .allowedOrigins("*") // Allow requests from *any* origin (e.g., localhost:5500)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Allow all standard methods
                .allowedHeaders("*"); // Allow all headers
    }
}
