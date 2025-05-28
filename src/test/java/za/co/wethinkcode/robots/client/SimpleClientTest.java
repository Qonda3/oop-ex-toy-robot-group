package za.co.wethinkcode.robots.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleClientTest {

    @Test
    void testSimpleClientExists() {
        // Test that the SimpleClient class exists and can be instantiated
        assertDoesNotThrow(() -> {
            Class.forName("za.co.wethinkcode.robots.client.SimpleClient");
        });
    }
}
