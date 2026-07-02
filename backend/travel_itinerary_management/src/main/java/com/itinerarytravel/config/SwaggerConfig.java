package com.itinerarytravel.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title(
                                "Itinerary Travel Planner API")

                        .version(
                                "1.0")

                        .description(
                                "REST API for Itinerary Travel Planner System")

                        .contact(

                                new Contact()

                                        .name(
                                                "Developer")

                                        .email(
                                                "developer@example.com"))

                        .license(

                                new License()

                                        .name(
                                                "MIT License")));

    }

}