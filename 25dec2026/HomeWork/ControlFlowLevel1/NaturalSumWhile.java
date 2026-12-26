import java.util.Scanner;

class NaturalSumWhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        if (number > 0) {

            int formulaSum = number * (number + 1) / 2;

            int sum = 0;
            int counter = 1;

            while (counter <= number) {
                sum = sum + counter;
                counter++;
            }

            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using while loop is " + sum);

            if (formulaSum == sum) {
                System.out.println("Both results are equal");
            } else {
                System.out.println("Both results are not equal");
            }

        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}