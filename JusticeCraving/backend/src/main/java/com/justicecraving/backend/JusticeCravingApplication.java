package com.justicecraving.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * JusticeCraving - Premium Food Ordering Platform
 * Main Application Entry Point
 * 
 * @author JusticeCraving Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaAuditing
public class JusticeCravingApplication {

    public static void main(String[] args) {
        SpringApplication.run(JusticeCravingApplication.class, args);
        System.out.println("""

                ╔═══════════════════════════════════════════════════════╗
                ║                                                       ║
                ║        🍔 JusticeCraving API Server Started 🍔       ║
                ║                                                       ║
                ║     "Serving Justice to Your Cravings"               ║
                ║                                                       ║
                ║     Server: http://localhost:8080                    ║
                ║     Swagger UI: http://localhost:8080/swagger-ui.html║
                ║     API Docs: http://localhost:8080/api-docs         ║
                ║                                                       ║
                ╚═══════════════════════════════════════════════════════╝
                """);
    }
}
