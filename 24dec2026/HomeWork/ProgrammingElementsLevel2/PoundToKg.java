import java.util.Scanner;

class PoundToKg {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double conversionFactor = 2.2;

        System.out.println("Enter weight in pounds:");
        double weight = input.nextDouble();

        double weightInKg = weight / conversionFactor;

        System.out.println("The weight of the person in pound is " +
                weight + " and in kg is " + weightInKg);

        input.close();
    }
}