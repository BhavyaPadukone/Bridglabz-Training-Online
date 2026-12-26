import java.util.Scanner;

class FactorialWhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        if (number >= 0) {

            long factorial = 1;
            int counter = 1;

            while (counter <= number) {
                factorial = factorial * counter;
                counter++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);

        } else {
            System.out.println("Factorial is not defined for negative numbers");
        }

        input.close();
    }
}