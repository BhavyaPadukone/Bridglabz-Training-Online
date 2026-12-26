package ClassWork;

import java.util.Scanner;
public class SaddlePoint {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter 9 numbers: ");
        int[][] arr= new int[3][3];
        for(int i =0; i<3; i++){
            for(int j=0; j<3; j++){
                arr[i][j]= sc.nextInt();
            }
        }

        int[] min = new int[3];
        int[] col = new int[3];
        for(int i=0; i<3; i++){
            min[i] = arr[i][0];
            col[i] =0;
            for(int j=0; j<3; j++){
                if(arr[i][j]<min[i]){
                    min[i]=arr[i][j];
                    col[i]=j;
                }
            }
        }

        boolean found = false;
        for(int i=0; i<3; i++){
            boolean isMax = true;
            for(int j=0; j<3; j++){
                if(arr[j][col[i]]>min[i]){
                    isMax = false;
                    break;
                }
            }
            if(isMax){
                System.out.println("Saddle Point: "+ min[i]+ " at Row:"+ (i+1)+ " ,Col:" +(col[i]+1));
                found = true;
            }
        }
        if(!found){
            System.out.println("No Saddle Point Found");
        }
        sc.close();
    }
}
