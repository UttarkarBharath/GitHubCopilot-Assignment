package com.banking.gateway.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi authApi() {
        return GroupedOpenApi.builder()
                .group("auth")
                .pathsToMatch("/auth/**")
                .build();
    }

    @Bean
    public GroupedOpenApi customerApi() {
        return GroupedOpenApi.builder()
                .group("customers")
                .pathsToMatch("/customers/**")
                .build();
    }

    @Bean
    public GroupedOpenApi accountApi() {
        return GroupedOpenApi.builder()
                .group("accounts")
                .pathsToMatch("/accounts/**")
                .build();
    }

    @Bean
    public GroupedOpenApi transferApi() {
        return GroupedOpenApi.builder()
                .group("transfers")
                .pathsToMatch("/transfers/**")
                .build();
    }

    @Bean
    public GroupedOpenApi fraudApi() {
        return GroupedOpenApi.builder()
                .group("fraud-audit")
                .pathsToMatch("/fraud-audit/**")
                .build();
    }
}
