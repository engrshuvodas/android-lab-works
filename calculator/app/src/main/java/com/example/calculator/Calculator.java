package com.example.calculator;

import java.math.BigDecimal;
import java.math.MathContext;

public class Calculator {

    public static String calculate(String first, String second, char operator) {
        BigDecimal a;
        BigDecimal b;
        try {
            a = new BigDecimal(first);
            b = new BigDecimal(second);
        } catch (NumberFormatException e) {
            return "Enter two numbers";
        }

        BigDecimal result;
        if (operator == '+') {
            result = a.add(b);
        } else if (operator == '-') {
            result = a.subtract(b);
        } else if (operator == '*') {
            result = a.multiply(b);
        } else {
            if (b.signum() == 0) {
                return "Cannot divide by zero";
            }
            result = a.divide(b, MathContext.DECIMAL64);
        }
        return "Result: " + result.stripTrailingZeros().toPlainString();
    }
}
