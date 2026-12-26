package ClassWork;

import java.util.Scanner;

public class SpiralMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println(" Enter 9 numbers: ");

        for (int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int top=0, bottom=2, left=0, right=2;
        System.out.println("Spiral order: ");
        while(top<=bottom && left<=right){

            for(int i=left; i<=right; i++){
                System.out.print(arr[top][i] + " ");
            }
            top++;

            for(int i=top; i<=bottom; i++){
                System.out.print(arr[i][right] + " ");
            }
            right--;

            if (top <=bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }


            if(left<=right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }
        sc.close();;
    }

}
