package edu.agh.wfiis.solid.ocp.task1;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntBinaryOperator;

public class Calculator {

    private final Map<String, IntBinaryOperator> operations;

    public Calculator() {
        this(StandardOperations.create());
    }

    Calculator(Map<String, IntBinaryOperator> operations) {
        this.operations = new HashMap<>(operations);
    }

    public Number calculate(String[] args) {
        int left = Integer.parseInt(args[0]);
        int right = Integer.parseInt(args[2]);
        String symbol = args[1];

        IntBinaryOperator operation = operations.get(symbol);
        if (operation == null) {
            throw new IllegalArgumentException(symbol + " is not supported");
        }

        int result = operation.applyAsInt(left, right);
        System.out.println(result);
        return result;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.calculate(args);
    }
}
