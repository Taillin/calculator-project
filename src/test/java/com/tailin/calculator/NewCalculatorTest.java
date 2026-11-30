package com.tailin.calculator;

import com.tailin.calculator.calculator.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NewCalculatorTest {
    Calculator calc = new Calculator();
    @Test
    void addOperationWorks() {
        Operation op = new AddOperation();
        assertEquals(5.0, op.execute(2, 3), 0.001);
    }

    @Test
    void subOperationWorks() {
        Operation op = new SubOperation();
        assertEquals(5.0, op.execute(8, 3), 0.001);
    }

    @Test
    void divideOperationWorks() {
        Operation op = new DivideOperation();
        assertEquals(5.0, op.execute(25, 5), 0.001);
    }

    @Test
    void mulOperationWorks() {
        Operation op = new Multiple();
        assertEquals(5.0, op.execute(1, 5), 0.001);
    }

    @Test
    void unknownOperatorThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(5, 3, "&"));
    }
}
