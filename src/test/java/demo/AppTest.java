package demo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    void addsNumbers() {
        assertEquals(4, App.add(2, 2));
    }
}
