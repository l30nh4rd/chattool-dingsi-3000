package at.ac.hcw;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void applicationIsConfigured() {
        assertEquals("Offline Chat-Tool", App.TITLE);
    }
}
