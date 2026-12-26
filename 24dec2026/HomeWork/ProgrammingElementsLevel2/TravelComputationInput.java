import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter name:");
        String name = input.nextLine();

        System.out.println("Enter starting city:");
        String fromCity = input.nextLine();

        System.out.println("Enter via city:");
        String viaCity = input.nextLine();

        System.out.println("Enter destination city:");
        String toCity = input.nextLine();

        System.out.println("Enter distance from starting city to via city:");
        double distanceFromToVia = input.nextDouble();

        System.out.println("Enter distance from via city to final city:");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.println("Enter travel time for first part in minutes:");
        int timeFromToVia = input.nextInt();

        System.out.println("Enter travel time for second part in minutes:");
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The total distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " miles and total time taken is " + totalTime + " minutes");

        input.close();
    }
}