import java.util.Scanner;

class HeightConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.println("Enter height in centimeters:");
        double heightCm = input.nextDouble();

        double totalInches = heightCm / centimetersPerInch;

        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;

        System.out.println("Your height in cm is " + heightCm +
                " while in feet is " + feet +
                " and inches is " + remainingInches);

        input.close();
    }
}