import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number:");
        double a = input.nextDouble();

        System.out.println("Enter second number:");
        double b = input.nextDouble();

        System.out.println("Enter operator (+, -, *, /):");
        String operator = input.next();

        switch (operator) {
            case "+":
                System.out.println("Result: " + (a + b));
                break;

            case "-":
                System.out.println("Result: " + (a - b));
                break;

            case "*":
                System.out.println("Result: " + (a * b));
                break;

            case "/":
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }
    }
}