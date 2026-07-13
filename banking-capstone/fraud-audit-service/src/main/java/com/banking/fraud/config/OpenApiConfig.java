package com.banking.fraud.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bankingFraudAuditOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fraud & Audit Service API")
                        .description("Fraud detection and audit logging APIs for the digital banking platform")
                        .version("1.0"));
    }
}
