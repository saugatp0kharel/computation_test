package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ComputationTest {

    private final Computation c = new Computation();

    @Test void testAdd() { assertEquals(7, c.add(3, 4)); }

    @Test void testSubtract() { assertEquals(-1, c.subtract(3, 4)); }

    @Test void testMultiply() { assertEquals(12, c.multiply(3, 4)); }

    @Test void testDivide() { assertEquals(2, c.divide(8, 4)); }

    @Test void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> c.divide(1, 0));
    }

    @Test void testIsEven() {
        assertTrue(c.isEven(10));
        assertFalse(c.isEven(7));
    }

    @Test void testMax() { assertEquals(9, c.max(9, 3)); }

    @Test void testAbs() {
        assertEquals(5, c.abs(5));
        assertEquals(5, c.abs(-5));
    }
}
