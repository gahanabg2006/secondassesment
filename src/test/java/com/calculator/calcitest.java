
package com.calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class calcitest {

    calci c = new calci();

    @Test
    public void testAddition() {
        assertEquals(30, c.add(20, 10));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, c.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(200, c.multiply(20, 10));
    }

    @Test
    public void testDivision() {
        assertEquals(2, c.divide(20, 10));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                     () -> c.divide(20, 0));
    }
}
