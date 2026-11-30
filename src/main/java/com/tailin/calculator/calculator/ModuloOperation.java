package com.tailin.calculator.calculator;

public class ModuloOperation implements Operation{
    @Override
    public double execute(double a, double b) {
        return a % b;
    }
}
