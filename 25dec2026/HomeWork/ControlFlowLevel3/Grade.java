import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter Physics marks:");
        double physics = input.nextDouble();

        System.out.println("Enter Chemistry marks:");
        double chemistry = input.nextDouble();

        System.out.println("Enter Maths marks:");
        double maths = input.nextDouble();

        double percentage = (physics + chemistry + maths) / 3;

        System.out.println("Percentage: " + percentage);

        if (percentage >= 80) {
            System.out.println("Grade A");
        } else if (percentage >= 70) {
            System.out.println("Grade B");
        } else if (percentage >= 60) {
            System.out.println("Grade C");
        } else if (percentage >= 50) {
            System.out.println("Grade D");
        } else if (percentage >= 40) {
            System.out.println("Grade E");
        } else {
            System.out.println("Grade R");
        }
    }
}