package com.university.lostandfound;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Basic smoke test — verifies that the Spring application context loads successfully.
 * Run with: mvn test
 */
@SpringBootTest
class LostAndFoundApplicationTests {

    @Test
    void contextLoads() {
        // If this test passes, Spring Boot started successfully with no errors.
        // It means all @Autowired dependencies were resolved, H2 connected, etc.
        System.out.println("Application context loaded successfully!");
    }
}
