import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    // ---------- Базові операції ----------
    @Test
    void testAdd() throws InvalidInputException {
        Assertions.assertEquals(5.0, calc.add(2, 3), 0.0001);
        Assertions.assertEquals(-1.0, calc.add(2, -3), 0.0001);
    }

    @Test
    void testSubtract() throws InvalidInputException {
        Assertions.assertEquals(-1.0, calc.subtract(2, 3), 0.0001);
    }

    @Test
    void testMultiply() throws InvalidInputException {
        Assertions.assertEquals(6.0, calc.multiply(2, 3), 0.0001);
        Assertions.assertEquals(0.0, calc.multiply(0, 99), 0.0001);
    }

    @Test
    void testDivide() throws InvalidInputException {
        Assertions.assertEquals(2.5, calc.divide(5, 2), 0.0001);
    }

    // ---------- Ділення на нуль ----------
    @Test
    void testDivideByZeroThrowsArithmeticException() {
        ArithmeticException ex = Assertions.assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
        Assertions.assertEquals("Ділення на нуль неможливе", ex.getMessage());
    }

    @Test
    void testDivideZeroByZeroThrowsArithmeticException() {
        Assertions.assertThrows(ArithmeticException.class, () -> calc.divide(0, 0));
    }

    // ---------- Власне виключення InvalidInputException ----------
    @Test
    void testSqrtOfNegativeThrowsInvalidInputException() {
        Assertions.assertThrows(InvalidInputException.class, () -> calc.sqrt(-4));
    }

    @Test
    void testSqrtOfValidNumbers() throws InvalidInputException {
        Assertions.assertEquals(3.0, calc.sqrt(9), 0.0001);
        Assertions.assertEquals(0.0, calc.sqrt(0), 0.0001);
    }

    @Test
    void testNaNAndInfinityAreRejected() {
        Assertions.assertThrows(InvalidInputException.class, () -> calc.add(Double.NaN, 1));
        Assertions.assertThrows(InvalidInputException.class, () -> calc.subtract(1, Double.POSITIVE_INFINITY));
        Assertions.assertThrows(InvalidInputException.class, () -> calc.multiply(Double.NEGATIVE_INFINITY, 2));
        Assertions.assertThrows(InvalidInputException.class, () -> calc.divide(Double.NaN, 2));
    }

    // ---------- Невірні вхідні дані (рядки замість чисел) ----------
    @Test
    void testStringInsteadOfNumber() {
        Assertions.assertThrows(InvalidInputException.class, () -> Main.calculate("abc", "5", "+"));
        Assertions.assertThrows(InvalidInputException.class, () -> Main.calculate("5", "xyz", "*"));
        Assertions.assertThrows(InvalidInputException.class, () -> Main.calculate("", "5", "-"));
    }

    @Test
    void testUnknownOperation() {
        Assertions.assertThrows(InvalidInputException.class, () -> Main.calculate("1", "2", "%"));
        Assertions.assertThrows(InvalidInputException.class, () -> Main.calculate("1", "2", ""));
    }

    // ---------- Інтеграція Main.calculate ----------
    @Test
    void testMainCalculateHappyPath() throws InvalidInputException {
        Assertions.assertEquals(7.0, Main.calculate("3", "4", "+"), 0.0001);
        Assertions.assertEquals(3.5, Main.calculate("7", "2", "/"), 0.0001);
        Assertions.assertEquals(2.5, Main.calculate("1,5", "1", "+"), 0.0001);   // кома як роздільник
        Assertions.assertEquals(4.0, Main.calculate("16", "ignored", "sqrt"), 0.0001);
    }

    @Test
    void testMainCalculateDivideByZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> Main.calculate("5", "0", "/"));
    }

    @Test
    void testMainCalculateSqrtNegative() {
        Assertions.assertThrows(InvalidInputException.class, () -> Main.calculate("-9", "0", "sqrt"));
    }
}
