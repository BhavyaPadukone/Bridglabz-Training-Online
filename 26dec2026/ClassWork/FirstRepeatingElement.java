package ClassWork;

import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
public class FirstRepeatingElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        System.out.println("How many number u want to enter ?");
        n= input.nextInt();
        System.out.println("Enter "+ n+ "elements");
        int [] arr = new int[n];
        for (int i=0;i<n;i++){
            arr[i]= input.nextInt();
        }

        Set<Integer> set = new HashSet<>();
        boolean found = false;
        for(int i=0;i<n; i++){
            if(set.contains(arr[i])){
                System.out.println("First Repeated Element is "+ arr[i]);
                found = true;
                break;
            }
            else {
                set.add(arr[i]);
            }
        }
        if(!found){
            System.out.println("No repeating element");
        }
    }
}
