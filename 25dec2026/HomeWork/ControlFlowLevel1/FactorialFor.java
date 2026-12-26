import java.util.Scanner;

class FactorialFor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        if (number >= 0) {

            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);

        } else {
            System.out.println("Factorial is not defined for negative numbers");
        }

        input.close();
    }
}