package com.qatraning2;

public class Calculator {
    public int sum (int a, int b) {
        return a + b;
    }
    public int multiply (int a, int b) {
        return a * b;
    }
    public double divide (int a, int b) {
       if (b == 0) {
           throw new ArithmeticException("Divide by zero");
       }

        return (double) a / b;
    }
}
