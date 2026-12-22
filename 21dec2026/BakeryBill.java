
public class BakeryBill {
    public static void main(String[] args) {

        int loaves = 3;
        int buns = 4;

        double breadTotal = loaves * 40.0;
        double bunTotal = buns * 15.0;
        double bagFee = 5.0;

        double total = breadTotal + bunTotal + bagFee;

        System.out.println("Bread Loaves  Rs " + breadTotal);
        System.out.println("Butter Buns  Rs " + bunTotal);
        System.out.println("Carry Bag Fee: Rs " + bagFee);
        System.out.println("Total Payable: Rs " + total);
    }
}
