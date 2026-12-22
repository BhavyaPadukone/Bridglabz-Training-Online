
public class FuelCost {
    public static void main(String[] args) {

        double distance = 240.0;
        double mileage = 16.0;
        double petrolPrice = 96.0;
        int friends = 4;

        double fuelNeeded = distance / mileage;

        double totalCost = fuelNeeded * petrolPrice;

        double share = totalCost / friends;

        System.out.println("Fuel Needed : " + fuelNeeded + " L");
        System.out.println("Total Fuel Cost: Rs " + totalCost);
        System.out.println("Share Per Head : Rs " + share);
    }
}
