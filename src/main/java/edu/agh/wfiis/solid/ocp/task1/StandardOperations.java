package edu.agh.wfiis.solid.ocp.task1;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntBinaryOperator;

final class StandardOperations {

    private StandardOperations() {
    }

    static Map<String, IntBinaryOperator> create() {
        Map<String, IntBinaryOperator> operations = new HashMap<>();
        operations.put("+", Integer::sum);
        operations.put("-", (left, right) -> left - right);
        operations.put("*", (left, right) -> left * right);
        operations.put("/", (left, right) -> left / right);
        return operations;
    }
}
