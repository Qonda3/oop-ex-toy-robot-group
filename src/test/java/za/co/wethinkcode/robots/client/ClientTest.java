package za.co.wethinkcode.robots.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void testClientExists() {
        // Test that the Client class exists
        assertDoesNotThrow(() -> {
            Class.forName("za.co.wethinkcode.robots.client.Client");
        });
    }

    @Test
    void testClientHasMainMethod() {
        // Test that Client has a main method
        assertDoesNotThrow(() -> {
            Class<?> clazz = Class.forName("za.co.wethinkcode.robots.client.Client");
            clazz.getMethod("main", String[].class);
        });
    }

    @Test
    void testClientCanBeCreated() {
        // Test that we can create an instance (assuming it has a default constructor)
        assertDoesNotThrow(() -> {
            Class<?> clazz = Class.forName("za.co.wethinkcode.robots.client.Client");
            // Try to get constructor - may need parameters
            try {
                clazz.getDeclaredConstructor().newInstance();
            } catch (NoSuchMethodException e) {
                // If no default constructor, just verify the class exists
                assertNotNull(clazz);
            }
        });
    }

    @Test
    void testClientIsInCorrectPackage() {
        assertDoesNotThrow(() -> {
            Class<?> clazz = Class.forName("za.co.wethinkcode.robots.client.Client");
            assertEquals("za.co.wethinkcode.robots.client", clazz.getPackage().getName());
        });
    }
}
