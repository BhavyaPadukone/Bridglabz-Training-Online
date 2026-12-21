public class Pract1 {
    public static void main(String[] args) {

        int[] units = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int peak = units[0];
        int peakMonth = 1;

        for (int i = 0; i < units.length; i++) {
            total += units[i];

            if (units[i] > peak) {
                peak = units[i];
                peakMonth = i + 1;
            }
        }

        double avg = (double) total / units.length;

        int count = 0;

        for (int i = 0; i < units.length; i++) {
            if (units[i] > avg) {
                count++;
            }
        }

        System.out.println("6-Month Average : " + avg);
        System.out.println("Peak Month : Month " + peakMonth + " (" + peak + " units)");
        System.out.println("Above-Average Mos : " + count);
    }
}
