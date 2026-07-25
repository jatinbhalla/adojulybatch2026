package com.example.website;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void shouldUseDefaultPortWhenNoConfigurationIsProvided() {
        System.clearProperty("server.port");
        assertEquals(8080, App.resolvePort(new String[0]));
    }

    @Test
    void shouldUseServerPortPropertyWhenAvailable() {
        System.setProperty("server.port", "9090");
        assertEquals(9090, App.resolvePort(new String[0]));
    }
}
