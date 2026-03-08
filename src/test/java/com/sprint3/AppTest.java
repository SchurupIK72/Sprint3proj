package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for App class
 */
public class AppTest {
    @Test
    public void testGetMessage() {
        String message = App.getMessage();
        assertNotNull(message);
        assertEquals("Welcome to Maven!", message);
    }
}
