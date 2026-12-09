package edu.agh.wfiis.solid.ocp.task1;


public class Calculator {

    private final OperationRegistry registry = new OperationRegistry();
    public Number calculate(String[] args) {
        int val1 = Integer.valueOf(args[0]);
        int val2 = Integer.valueOf(args[2]);
        String operator = args[1];

        Operation operation = registry.getOperation(operator);
        if (operation == null) {
            throw new IllegalArgumentException(operator + " is not supported");
        }
        Number result = operation.calculate(val1, val2);
        System.out.println(result);
        return result;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.calculate(new String[]{"1", "+", "2"});
    }
}
