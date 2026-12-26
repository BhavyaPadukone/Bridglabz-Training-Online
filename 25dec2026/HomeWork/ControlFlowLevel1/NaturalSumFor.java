import java.util.Scanner;

class NaturalSumFor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        if (number > 0) {

            int formulaSum = number * (number + 1) / 2;

            int sum = 0;

            for (int i = 1; i <= number; i++) {
                sum = sum + i;
            }

            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using for loop is " + sum);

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