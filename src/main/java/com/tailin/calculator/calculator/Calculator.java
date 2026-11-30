package com.tailin.calculator.calculator;
import java.util.HashMap;
import java.util.Map;

public class Calculator{
    private final Map<String, Operation> operations = new HashMap<>();

    public Calculator() {
        operations.put("+", new AddOperation());
        operations.put("-", new SubOperation());
        operations.put("*", new Multiple());
        operations.put("/", new DivideOperation());
        operations.put("%", new ModuloOperation());
    }

    public double calculate(double a, double b, String op) {
        Operation operation = operations.get(op);
        if (operation == null) {
            throw new IllegalArgumentException("Incorrect operation");
        }
        return operation.execute(a, b);
    }
}
