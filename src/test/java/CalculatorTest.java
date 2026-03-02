import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;
    private static final double DELTA = 1e-9; // 1 * 10^-9 = 0.0000000001

    @BeforeEach
    public void clearCalculator() {
        calculator = new Calculator();
        calculator.reset();
    }

    @Test
    public void testAdd() {
        calculator.add(1);
        calculator.add(2);
        assertEquals(3.0, calculator.getResult(), DELTA,
                "The sum of numbers 1 and 2 is incorrect");
    }

    @Test
    public void testSubtract() {
        calculator.add(10);
        calculator.subtract(2);
        assertEquals(8.0, calculator.getResult(), DELTA,
                "The difference between 10 and 2 is incorrect");
    }

    @Test
    @DisplayName("Test division 8 / 2")
    public void testDivide() {
        calculator.add(8);
        calculator.divide(2);
        assertEquals(4.0, calculator.getResult(), DELTA,
                "Division 8/2 is incorrect");
    }

    @Test
    @DisplayName("Test division by zero")
    public void testDivideByZero() {
        ArithmeticException exception =
                assertThrows(ArithmeticException.class, () -> calculator.divide(0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @Test
    public void testMultiply() {
        calculator.add(5);
        calculator.multiply(3);
        assertEquals(15.0, calculator.getResult(), DELTA,
                "Multiplication 5*3 is incorrect");
    }
}