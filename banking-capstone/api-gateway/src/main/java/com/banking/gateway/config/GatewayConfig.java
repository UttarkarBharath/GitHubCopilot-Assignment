package com.banking.gateway.config;

import com.banking.gateway.filter.JwtAuthenticationFilter;
import com.banking.gateway.filter.LoggingFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final LoggingFilter loggingFilter;

    public GatewayConfig(JwtAuthenticationFilter jwtAuthenticationFilter, LoggingFilter loggingFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.loggingFilter = loggingFilter;
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/auth/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .filter(loggingFilter.apply(new LoggingFilter.Config()))
                                .stripPrefix(1))
                        .uri("lb://AUTH-SERVICE"))
                .route("customer-service", r -> r.path("/customers/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .filter(loggingFilter.apply(new LoggingFilter.Config()))
                                .stripPrefix(1))
                        .uri("lb://CUSTOMER-SERVICE"))
                .route("account-service", r -> r.path("/accounts/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .filter(loggingFilter.apply(new LoggingFilter.Config()))
                                .stripPrefix(1))
                        .uri("lb://ACCOUNT-SERVICE"))
                .route("transfer-service", r -> r.path("/transfers/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .filter(loggingFilter.apply(new LoggingFilter.Config()))
                                .stripPrefix(1))
                        .uri("lb://TRANSFER-SERVICE"))
                .route("fraud-audit-service", r -> r.path("/fraud-audit/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .filter(loggingFilter.apply(new LoggingFilter.Config()))
                                .stripPrefix(1))
                        .uri("lb://FRAUD-AUDIT-SERVICE"))
                .build();
    }
}
