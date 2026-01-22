package OOPS.ExceptionHandling;

public class Calculator {

    public static void main(String[] args) {

        try {
            // Provide two numbers here
            double num1 = 10;
            double num2 = 0;

            System.out.println("Addition: " + (num1 + num2));
            System.out.println("Subtraction: " + (num1 - num2));
            System.out.println("Multiplication: " + (num1 * num2));

            // Division handling
            if (num2 == 0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }
            System.out.println("Division: " + (num1 / num2));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
}
