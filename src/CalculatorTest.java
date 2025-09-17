import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Calculator class.
 * 
 * @author Neo Chen Yue
 * @version 1.1 17 Sep 2025
 */

 public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAddition() {
        calculator.setOperation(new Addition());
        assertEquals(8, calculator.calculate(5, 3));
        assertEquals(-2, calculator.calculate(5, -7));
        assertEquals(0, calculator.calculate(0, 0));
        assertEquals(2.5, calculator.calculate(1.5, 1.0));
        assertEquals(-10, calculator.calculate(-4, -6));
    }

    @Test
    void testSubtraction() {
        calculator.setOperation(new Subtraction());
        assertEquals(2, calculator.calculate(5, 3));
        assertEquals(12, calculator.calculate(5, -7));
        assertEquals(0, calculator.calculate(0, 0));
        assertEquals(0.5, calculator.calculate(1.5, 1.0));
        assertEquals(2, calculator.calculate(-4, -6));
    }

    @Test
    void testMultiplication() {
        calculator.setOperation(new Multiplication());
        assertEquals(15, calculator.calculate(5, 3));
        assertEquals(-35, calculator.calculate(5, -7));
        assertEquals(0, calculator.calculate(0, 0));
        assertEquals(1.5, calculator.calculate(1.5, 1.0));
        assertEquals(24, calculator.calculate(-4, -6));
    }
    @Test
    void testDivision() {
        calculator.setOperation(new Division());
        assertEquals(2, calculator.calculate(6, 3));
        assertEquals(-0.5, calculator.calculate(5, -10));
        assertEquals(1.5, calculator.calculate(1.5, 1.0));
        assertEquals(0.6666666666666666, calculator.calculate(-4, -6));
        assertEquals(-2, calculator.calculate(-6, 3));
    }

    @Test
    void testDivisionByZero() {
        calculator.setOperation(new Division());
        assertThrows(IllegalArgumentException.class, () ->
            calculator.calculate(5, 0));
        }

    @Test
    void testCalculateWithoutOperationThrowsException() {
        // Do not set any operation
        assertThrows(IllegalStateException.class, () -> 
            calculator.calculate(5, 3));
    }
}