package com.tailin.calculator.calculator;

public class SubOperation implements Operation{
    @Override
    public double execute(double a, double b) {
        return a - b;
    }
}
