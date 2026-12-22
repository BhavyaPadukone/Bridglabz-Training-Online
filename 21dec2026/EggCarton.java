
public class EggCarton {
    public static void main(String[] args) {

        int totalEggs = 149;

        int fullTrays = totalEggs / 12;

        int leftoverEggs = totalEggs % 12;

        System.out.println("Total Eggs : " + totalEggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs : " + leftoverEggs);
    }
}
