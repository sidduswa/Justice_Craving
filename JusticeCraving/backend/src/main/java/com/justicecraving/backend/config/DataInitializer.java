package com.justicecraving.backend.config;

import com.justicecraving.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Application Initialization
 * Creates default admin user on startup
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final AuthService authService;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            log.info("🔧 Initializing application data...");

            // Create default admin user
            try {
                authService.createAdminUser(
                        "admin",
                        "admin@justicecraving.com",
                        "admin123");
                log.info("✅ Admin user initialized (username: admin, password: admin123)");
            } catch (Exception e) {
                log.warn("⚠️  Admin user might already exist");
            }

            log.info("🎉 Application initialization complete!");
        };
    }
}
