import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter weight in kg:");
        double weight = input.nextDouble();

        System.out.println("Enter height in cm:");
        double height = input.nextDouble();

        double heightMeter = height / 100;
        double bmi = weight / (heightMeter * heightMeter);

        System.out.println("BMI: " + bmi);

        if (bmi <= 18.4) {
            System.out.println("Underweight");
        } else if (bmi <= 24.9) {
            System.out.println("Normal");
        } else if (bmi <= 39.9) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obese");
        }
    }
}