package com.banking.gateway.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class DiscoveryConfig {
    // No custom DiscoveryClientRouteDefinitionLocator bean is needed.
    // Spring Cloud Gateway auto-configures discovery client route support.
}
