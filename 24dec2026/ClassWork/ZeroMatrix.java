package ClassWork;

public class ZeroMatrix {
    public static void main(String[] args) {

        int[][] arr = {
                {0, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        boolean[] zeroRow = new boolean[3];
        boolean[] zeroCol = new boolean[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (arr[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (zeroRow[i] || zeroCol[j]) {
                    arr[i][j] = 0;
                }
            }
        }

        System.out.println("Output:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
