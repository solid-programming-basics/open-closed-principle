package edu.agh.wfiis.solid.ocp.task1;

import java.util.Map;

public class Calculator {

    // This can be in a separate Selector class
    private final Map<String, Operation> operations = Operations.getAll();

    public Number calculate(String[] args) {
        int val1 = Integer.valueOf(args[0]);
        int val2 = Integer.valueOf(args[2]);
        String operator = args[1];

        Operation operation = operations.get(operator);

        double result = operation.calculate(val1, val2);
        System.out.println(result);
        return result;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.calculate(args);
    }
}
