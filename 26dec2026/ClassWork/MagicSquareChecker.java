package ClassWork;

import java.util.Scanner;
public class MagicSquareChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [][] arr = new int[3][3];
        System.out.println("Enter 9 numbers");
        for(int i= 0; i<3; i++){
            for(int j=0; j<3; j++){
                arr[i][j]= input.nextInt();
            }
        }
        int sum = arr[0][0]+arr[0][1]+arr[0][2];
        boolean isMagic = true;


        for(int i =0; i<3; i++){
            int calSum=0;
            for(int j=0; j<3; j++){
                calSum = calSum+ arr[i][j];
            }
            if(calSum!=sum){
                isMagic=false;
                break;
            }
        }
        for(int i =0; i<3; i++){
            int calSum=0;
            for(int j=0; j<3; j++){
                calSum = calSum+ arr[j][i];
            }
            if(calSum!=sum){
                isMagic=false;
                break;
            }
        }

        int dia1=0;
        int dia2=0;
        for(int i =0; i<3; i++) {
            dia1 = dia1 + arr[i][i];
            dia2 =dia2 +arr[i][2-i];
        }
        if(dia1!=sum || dia2 != sum){
            isMagic=false;

        }




        if(isMagic){
            System.out.println("Magic Square Check: Valid: (Target Sum: "+ sum +" )");
        }
        else{
            System.out.println("Magic Square Check: Invalid");
        }

    }
}
