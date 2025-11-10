package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComputationTest {
    private final Computation c = new Computation();

    @Test void add_ok()      { assertEquals(7, c.add(3,4)); }
    @Test void subtract_ok() { assertEquals(-1, c.subtract(3,4)); }
    @Test void multiply_ok() { assertEquals(12, c.multiply(3,4)); }

    @Test void divide_ok()   { assertEquals(2, c.divide(8,4)); }
    @Test void divide_by_zero() {
        assertThrows(IllegalArgumentException.class, () -> c.divide(5,0));
    }

    @Test void even_and_abs() {
        assertTrue(c.isEven(10));
        assertFalse(c.isEven(11));
        assertEquals(5, c.abs(5));
        assertEquals(5, c.abs(-5));
    }

    @Test void max_ok() { assertEquals(9, c.max(9, -1)); }
}
