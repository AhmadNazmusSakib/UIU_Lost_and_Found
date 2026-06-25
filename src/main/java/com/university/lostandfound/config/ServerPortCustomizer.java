package com.university.lostandfound.config;

import org.springframework.stereotype.Component;

/**
 * No custom port configuration; rely on server.port property.
 */
@Component
public class ServerPortCustomizer {
    // No implementation needed.
}


import org.springframework.boot.web.server.ConfigurableWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.stereotype.Component;

/**
 * Force the embedded server to listen on port 8080 regardless of configuration files.
 * This ensures a predictable localhost URL for the user.
 */
@Component
public class ServerPortCustomizer implements WebServerFactoryCustomizer<ConfigurableWebServerFactory> {
    @Override
    public void customize(ConfigurableWebServerFactory factory) {
        // factory.setPort(8080);
    }
}
