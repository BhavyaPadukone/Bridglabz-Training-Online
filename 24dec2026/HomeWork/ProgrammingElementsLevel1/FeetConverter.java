import java.util.Scanner;

class FeetConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int feetPerYard = 3;
        int yardsPerMile = 1760;

        System.out.println("Enter distance in feet:");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("Distance in yards is " + distanceInYards +
                " and distance in miles is " + distanceInMiles);

        input.close();
    }
}