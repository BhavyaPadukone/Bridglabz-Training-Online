import java.util.Scanner;

class SumUntilNegative {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0.0;

        while (true) {

            System.out.println("Enter a number:");
            double number = input.nextDouble();

            if (number <= 0) {
                break;
            }

            total = total + number;
        }

        System.out.println("Total sum is " + total);

        input.close();
    }
}