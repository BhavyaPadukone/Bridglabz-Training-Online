import java.util.Scanner;

class AthleteRun {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter first side:");
        double side1 = input.nextDouble();

        System.out.println("Enter second side:");
        double side2 = input.nextDouble();

        System.out.println("Enter third side:");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;

        double totalDistance = 5 * 1000;

        double rounds = totalDistance / perimeter;

        System.out.println("The total number of rounds the athlete " +
                "will run is " + rounds + " to complete 5 km");

        input.close();
    }
}