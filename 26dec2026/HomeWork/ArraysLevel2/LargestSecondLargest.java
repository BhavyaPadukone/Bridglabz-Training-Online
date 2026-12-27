package HomeWork.ArraysLevel2;

import java.util.Scanner;

public class LargestSecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        if (number < 0) {
            number = -number;
        }

        int[] digits = new int[19];
        int index = 0;

        if (number == 0) {
            digits[index++] = 0;
        }

        while (number > 0) {
            digits[index] = (int)(number % 10);
            index++;
            number = number / 10;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("No second-largest distinct digit");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }
    }
}