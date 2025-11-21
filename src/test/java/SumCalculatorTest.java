import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SumCalculatorTest {
    SumCalculator calculator;

    @BeforeEach
    public void beforeEach() {
        calculator = new SumCalculator();
    }

    @Test
    public void testThatSumFor1HandledCorrectly() {
        int expected = 1;
        int actual = calculator.sum(1);
        assertEquals(expected, actual);
    }

    @Test
    public void testThatSumFor3HandledCorrectly() {
        int expected = 6;
        int actual = calculator.sum(3);
        assertEquals(expected, actual);
    }

    @Test
    public void testThatSumFor6HandledCorrectly() {
        int expected = 21;
        int actual = calculator.sum(6);
        assertEquals(expected, actual);
    }

    @Test
    public void testThatSumFor0HandledCorrectly() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sum(0));
    }
}