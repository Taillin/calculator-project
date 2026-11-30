package com.tailin.calculator.calculator;

public class DivideOperation implements Operation{
    @Override
    public double execute(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide on 0");
        }
        return a / b;
    }
}
