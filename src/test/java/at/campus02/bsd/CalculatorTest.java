package at.campus02.bsd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ================= ADD =================

    @Test
    void testAddPositive() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testAddZero() {
        assertEquals(5, calculator.add(5, 0));
    }

    @Test
    void testAddNegative() {
        assertEquals(-2, calculator.add(-5, 3));
    }

    // ================= SUBTRACT =================

    @Test
    void testSubtractPositive() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void testSubtractZero() {
        assertEquals(5, calculator.subtract(5, 0));
    }

    @Test
    void testSubtractNegativeResult() {
        assertEquals(-2, calculator.subtract(3, 5));
    }

    // ================= MULTIPLY =================

    @Test
    void testMultiplyPositive() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void testMultiplyWithZero() {
        assertEquals(0, calculator.multiply(5, 0));
    }

    @Test
    void testMultiplyNegative() {
        assertEquals(-15, calculator.multiply(-5, 3));
    }

    // ================= DIVIDE =================

    @Test
    void testDividePositive() {
        assertEquals(5, calculator.divide(15, 3));
    }

    @Test
    void testDivideRounded() {
        assertEquals(2, calculator.divide(5, 2));
    }

    @Test
    void testDivideNegative() {
        assertEquals(-5, calculator.divide(-15, 3));
    }
}