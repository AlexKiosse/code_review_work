import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void add() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(2, -3));
        assertEquals(0, calculator.add(-5, 5));
    }

    @Test
    void dif() {
        Calculator calculator = new Calculator();
        assertEquals(-1, calculator.dif(2, 3));
        assertEquals(5, calculator.dif(2, -3));
        assertEquals(-10, calculator.dif(-5, 5));
    }

    @Test
    void div() {
        Calculator calculator = new Calculator();

        assertEquals(2, calculator.div(10, 5));
        assertEquals(-2, calculator.div(-10, 5));
        assertEquals(3, calculator.div(10, 3));
    }

    @Test
    void times() {
        Calculator calculator = new Calculator();
        assertEquals(15, calculator.times(3, 5));
        assertEquals(-15, calculator.times(3, -5));
        assertEquals(0, calculator.times(0, 100));
        assertEquals(25, calculator.times(-5, -5));
    }

    @Test
    void solver() {
        Calculator calculator = new Calculator();
        // (10 + 5) * 2 - (4 / 2) = 28
        assertEquals(28, calculator.solver());
    }
}