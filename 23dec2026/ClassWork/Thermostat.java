package ClassWork;

import java.util.Scanner;
public class Thermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Season(S/W):");
        char season = sc.next().charAt(0);

        System.out.println("Enter Room Temp:");
        int temp = sc.nextInt();

        String mode ="";
        int target = 0;

        if(season == 'S'){
            if(temp>28){
                mode = "High Cool";
                target = 22;
            }else if(temp >=23){
                mode = "Eco Cool";
                target = 24;
            }else {
                mode = "fan Only ";
                target = temp;
            }

        } else if (season == 'W') {
            if(temp < 16) {
                mode = "High Heat";
                target = 24;
            }else if( temp<=22){
                mode = "Eco Heat";
                target = 21;
            }else {
                mode = "Fan Only";
                target = temp;
            }
        } else{
            System.out.println("Invalid Season");
            return;
        }
        System.out.println("Season:"+ season + "  Temp:" + temp + "  Mode:" +mode );
        System.out.println("Recommended Target Temp:" + target);

        sc.close();
    }
}
