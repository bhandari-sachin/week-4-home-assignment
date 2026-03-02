import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

public class ExtraTest extends AbstractParent {

    private static Calculator calculator = new Calculator();
    private static final double DELTA = 0.001;

    // Parameter arrays (input, expected)
    private static final double[][] SQUARE_CASES = {
            {2, 4},
            {4, 16},
            {5, 25}
    };

    @BeforeAll
    public static void testPowerOn() {
        System.out.println("@BeforeAll Power ON (before the first test)");
        calculator.powerOn();
    }

    @AfterAll
    public static void testPowerOff() {
        System.out.println("@AfterAll Power OFF (all tests executed).");
        calculator.powerOff();
        calculator = null;
    }

    @BeforeEach
    public void testReset() {
        System.out.println("  Reset calculator.");
        calculator.reset();
        assertEquals(0.0, calculator.getResult(), DELTA, "Reset failed");
    }

    // Convert array -> MethodSource
    static Stream<Arguments> squareCases() {
        return Stream.of(SQUARE_CASES).map(a -> Arguments.of(a[0], a[1]));
    }

    @ParameterizedTest(name = "square({0}) = {1}")
    @MethodSource("squareCases")
    public void testSquareParameterized(double input, double expected) {
        calculator.square(input);
        assertEquals(expected, calculator.getResult(), DELTA, "Squaring is incorrect");
    }

    @Test
    public void testSquareRoot2() {
        calculator.squareRoot(2);
        assertEquals(Math.sqrt(2), calculator.getResult(), DELTA, "Square root of 2 is incorrect");
    }

    @Test
    @DisplayName("Test negative square root")
    public void testSquareRootNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.squareRoot(-4));
    }
}