/**
 * Unit test for Calculator class.
 */
package at.campus02.bsd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void testFactorial() {
        Calculator calc = new Calculator();

        assertEquals(1, calc.factorial(0));
        assertEquals(1, calc.factorial(1));
        assertEquals(2, calc.factorial(2));
        assertEquals(6, calc.factorial(3));
    }
}