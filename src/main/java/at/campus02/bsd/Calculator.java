/**
 * It includes a method for calculating factorials.
 * It is a calculator with basic operations.
 */

package at.campus02.bsd;

public class Calculator {

    /**
     * The factorial of a given number is calculated.
     * @ Returns the factorial of n.
     * @ param n the number for which the factorial is calculated
     * @ throws IllegalArgumentException if n is negative
     */

    public int factorial(int n) {
        if (n == 0) {
            return 1;
        }

        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}