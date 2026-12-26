import java.util.Scanner;

class KilometerInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double conversionFactor = 1.6;

        System.out.println("Enter distance in kilometers:");
        double kilometers = input.nextDouble();

        double miles = kilometers / conversionFactor;

        System.out.println("The total miles is " + miles +
                " mile for the given " + kilometers + " km");

        input.close();
    }
}