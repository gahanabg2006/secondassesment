
package com.calculator;

public class calci {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public static void main(String[] args) {

        calci calculator = new calci();

        System.out.println("Addition: " + calculator.add(20, 10));
        System.out.println("Subtraction: " + calculator.subtract(20, 10));
        System.out.println("Multiplication: " + calculator.multiply(20, 10));
        System.out.println("Division: " + calculator.divide(20, 10));
    }
}
