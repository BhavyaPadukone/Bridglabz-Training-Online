public class IncomeTaxCalculator {
    public static void main(String[] args) {

        double income = 1400000;
        double tax = 0;

        if (income <= 300000) {
            tax = 0;
        }
        else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        }
        else if (income <= 1200000) {
            tax = (400000 * 0.05) +
                  (income - 700000) * 0.10;
        }
        else {
            tax = (400000 * 0.05) +
                  (500000 * 0.10) +
                  (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.println("Base Tax : Rs " + tax);
        System.out.println("Cess (4%) : Rs " + cess);
        System.out.println("Total Tax : Rs " + totalTax);
        System.out.println("Net Take-Home : Rs " + takeHome);
    }
}