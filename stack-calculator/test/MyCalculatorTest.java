import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyCalculatorTest {

    private final MyCalculator calculator = new MyCalculator();

    @Test
    void calculatesFromLeftToRight() {
        assertEquals(15.0, calculator.calculate("12+4*3+"));
    }

    @Test
    void calculatesNestedOperations() {
        assertEquals(7.0, calculator.calculate("123*+"));
        assertEquals(14.0, calculator.calculate("5 1 2 + 4 * + 3 -"));
    }

    @Test
    void keepsTheOrderOfTheOperands() {
        assertEquals(6.0, calculator.calculate("82-"));
        assertEquals(4.0, calculator.calculate("82/"));
    }

    @Test
    void rejectsInvalidExpressions() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate("1+"));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate("12"));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(""));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate("12x"));
    }
}
