package edu.agh.wfiis.solid.ocp.task1;
import java.util.HashMap;
import java.util.Map;

public class OperationRegistry {
    private final Map<String, Operation> operations = new HashMap<>();

    public OperationRegistry() {
       operations.put("+", new Addition());
       operations.put("-", new Subtration());
       operations.put("*", new Multiplication());
    }

    public Operation getOperation(String operator) {
        return operations.get(operator);
    }
}
