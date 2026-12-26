import java.util.Scanner;

class SumUntilZero {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0.0;

        System.out.println("Enter a number (0 to stop):");
        double number = input.nextDouble();

        while (number != 0) {

            total = total + number;

            System.out.println("Enter another number (0 to stop):");
            number = input.nextDouble();
        }

        System.out.println("Total sum is " + total);

        input.close();
    }
}