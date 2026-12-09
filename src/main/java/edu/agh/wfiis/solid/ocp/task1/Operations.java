package edu.agh.wfiis.solid.ocp.task1;

import java.util.Map;

public class Operations {

    public static Map<String, Operation> getAll() {
        return Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> a / b
        );
    }
}
