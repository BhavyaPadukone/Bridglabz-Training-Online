import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter salary:");
        double salary = input.nextDouble();

        System.out.println("Enter years of service:");
        int yearsOfService = input.nextInt();

        double bonusPercent = 5;
        double bonus = 0;

        if (yearsOfService > 5) {
            bonus = salary * bonusPercent / 100;
        }

        System.out.println("Employee bonus is INR " + bonus);

        input.close();
    }
}