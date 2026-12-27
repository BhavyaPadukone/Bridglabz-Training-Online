package HomeWork.ArraysLevel2;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        if (number < 0) {
            number = -number;
        }

        long temp = number;
        int count = 0;

        if (temp == 0) {
            count = 1;
        }

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        int[] digits = new int[count];
        int[] reverse = new int[count];

        for (int i = 0; i < count; i++) {
            digits[i] = (int)(number % 10);
            number = number / 10;
        }

        for (int i = 0; i < count; i++) {
            reverse[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed number = ");

        for (int i = 0; i < count; i++) {
            System.out.print(digits[i]);
        }
    }
}
