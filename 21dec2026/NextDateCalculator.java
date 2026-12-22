
import java.util.Scanner;

public class NextDateCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter day:");
        int day = sc.nextInt();

        System.out.println("Enter month:");
        int month = sc.nextInt();

        System.out.println("Enter year:");
        int year = sc.nextInt();

        int days = 0;

        if (month == 2) {

            if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            }
            else {
                days = 28;
            }

        }
        else if (month == 8 || month % 2 == 1) {
            days = 31;
        }
        else {
            days = 30;
        }


        if (day < days) {
            day++;
        }
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);

        sc.close();
    }
}
