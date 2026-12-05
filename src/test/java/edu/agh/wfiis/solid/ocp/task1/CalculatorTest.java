package edu.agh.wfiis.solid.ocp.task1;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private final Calculator underTest = new Calculator();

    @Test
    public void shouldAddValues() {
        Number result = underTest.calculate(new String[]{"1", "+", "2"});
        assertEquals(3, result);
    }

    @Test
    public void shouldSubtractValues() {
        Number result = underTest.calculate(new String[]{"1", "-", "2"});
        assertEquals(-1, result);
    }

    @Test
    public void shouldMultiplyValues() {
        Number result = underTest.calculate(new String[]{"-3", "*", "4"});
        assertEquals(-12, result);
    }

    @Test
    public void shouldDivideValuesUsingIntegerArithmetic() {
        Number result = underTest.calculate(new String[]{"7", "/", "2"});
        assertEquals(3, result);
    }

    @Test
    public void shouldFailWhenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> underTest.calculate(new String[]{"1", "/", "0"}));
    }

    @Test
    public void shouldFailWhenOperatorIsUnsupported() {
        assertThrows(IllegalArgumentException.class, () -> underTest.calculate(new String[]{"1", "%", "2"}));
    }

    @Test
    public void shouldExecuteAnInjectedOperation() {
        Calculator calculator = new Calculator(Collections.singletonMap("%", (left, right) -> left % right));

        assertEquals(1, calculator.calculate(new String[]{"7", "%", "2"}));
    }
}
