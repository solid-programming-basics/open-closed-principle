package edu.agh.wfiis.solid.ocp.task1;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntBinaryOperator;

public class Calculator {

    private final Map<String, IntBinaryOperator> operations;

    public Calculator() {
        this(defaultOperations());
    }

    public Calculator(Map<String, IntBinaryOperator> operations) {
        this.operations = new HashMap<>(operations);
    }

    public Number calculate(String[] args) {
        int val1 = Integer.parseInt(args[0]);
        int val2 = Integer.parseInt(args[2]);
        String operator = args[1];

        IntBinaryOperator operation = operations.get(operator);
        if (operation == null) {
            throw new IllegalArgumentException(operator + " is not supported");
        }

        int result = operation.applyAsInt(val1, val2);
        System.out.println(result);
        return result;
    }

    private static Map<String, IntBinaryOperator> defaultOperations() {
        Map<String, IntBinaryOperator> operations = new HashMap<>();
        operations.put("+", (a, b) -> a + b);
        operations.put("-", (a, b) -> a - b);
        operations.put("*", (a, b) -> a * b);
        operations.put("/", (a, b) -> a / b);
        return operations;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.calculate(new String[]{"1", "+", "2"});
        calculator.calculate(new String[]{"5", "-", "8"});
        calculator.calculate(new String[]{"6", "*", "3"});
        calculator.calculate(new String[]{"10", "/", "2"});
    }
}
