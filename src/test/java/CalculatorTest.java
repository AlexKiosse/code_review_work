import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void add() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(0, calc.add(0, 0));
        assertEquals(-1, calc.add(2, -3));
        assertEquals(Integer.MIN_VALUE, calc.add(Integer.MAX_VALUE, 1));
    }

    @Test
    void dif() {
        assertEquals(2, calc.dif(5, 3));
        assertEquals(-5, calc.dif(0, 5));
        assertEquals(0, calc.dif(7, 7));
        assertEquals(-1, calc.dif(Integer.MIN_VALUE, 1));
    }

    @Test
    void div() {
        assertEquals(2, calc.div(10, 5));
        assertEquals(-3, calc.div(9, -3));
        assertEquals(0, calc.div(1, 2));
    }

    @Test
    void divThrowsOnZero() {
        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calc.div(10, 0)
        );
        assertEquals("Деление на ноль!", ex.getMessage());
    }

    @Test
    void times() {
        assertEquals(12, calc.times(3, 4));
        assertEquals(0, calc.times(0, 100));
        assertEquals(-6, calc.times(2, -3));
        assertEquals(-8, calc.times(-2, 4));
    }

    @Test
    void solver() {
        assertEquals(42, calc.solver());
    }
}