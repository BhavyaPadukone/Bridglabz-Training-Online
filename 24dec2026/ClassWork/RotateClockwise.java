package ClassWork;

import java.util.Scanner;
public class RotateClockwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 9 Elements");
        int arr[][]= new int[3][3];
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<3; i++){
            for(int j=i+1; j<3; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i]=temp;
            }
        }
        int left =0, right =2;
        for(int i=0; i<3; i++){
            int temp = arr[i][left];
            arr[i][left]= arr[i][right];
            arr[i][right]= temp;

        }

        System.out.println("Rotated 90 Clockwise: ");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
