
public class TemperatureConverter {
    public static void main(String[] args) {

        double celsius = 38.0;

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        System.out.println("Celsius : " + celsius + " C");
        System.out.println("Fahrenheit: " + fahrenheit + " F");

        if (celsius >= 37.5) {
            System.out.println("Status : Fever Alert");
        }
        else {
            System.out.println("Status : Normal Reading");
        }
    }
}
