package ClassWork;

import java.util.Scanner;
public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a, b and c:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double d = b*b - 4*a*c;
        System.out.println("Discriminant:"+d);

        if(d>0){
            System.out.println("Nature:2 Real Roots");
            System.out.println( "Root 1:"+ (-b + Math.sqrt(d))/(2*a) + "Root 2:"+(-b - Math.sqrt(d))/(2*a));
        }

        else if (d==0){
            System.out.println("Nature:1 Repeated Real Root");
            System.out.println("Root:" + (-b / (2.0 * a)));
        }
        else{
            System.out.println("Nature: Complex Root");
        }

        sc.close();
    }
}
