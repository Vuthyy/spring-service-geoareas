package com.wing.service.address.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API service-address Swagger")
                        .version("1.0.0-SNAPSHOT")
                        .description("""
                                API service-address Swagger documentation with JWT Authorization.
                        
                                [service-address  - Website](https://www.service-address .com)
                                [Send email to service-address ](mailto:support@wingbank.com)""")
                        .contact(new Contact()
                                .name("service-address")
                                .email("service-address@gmail.com")
                                .url("https://www.service-address .com"))
                        .license(new License()
                                .name("service-address  API License")
                                .url("https://www.service-address .com/license")));
    }
}
