package at.ac.hcw;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void applicationIsConfigured() {
        assertEquals("chattoo-dingsi-3000", App.TITLE);
    }
}
