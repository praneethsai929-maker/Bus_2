package com.project.bus_2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class Bus2ApplicationTests {

    @Test
    @DisplayName("Application context loads successfully")
    void contextLoads() {
        // Verifies the Spring context starts up without errors
    }
}
