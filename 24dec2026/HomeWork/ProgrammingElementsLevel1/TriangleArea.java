import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double centimetersPerInch = 2.54;

        System.out.println("Enter base in inches:");
        double base = input.nextDouble();

        System.out.println("Enter height in inches:");
        double height = input.nextDouble();

        double areaSquareInches = 0.5 * base * height;
        double areaSquareCm = areaSquareInches *
                centimetersPerInch * centimetersPerInch;

        System.out.println("Area in square inches is " + areaSquareInches +
                " and area in square centimeters is " + areaSquareCm);

        input.close();
    }
}