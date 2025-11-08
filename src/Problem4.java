import java.util.Arrays;

public class Problem4 {
    static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 2},
                {3, 4, 3, 4},
                {5, 6, 2, 3},
                {7, 8, 1, 3}
        };

        int row1 = 0;
        int row2 = 2;
        for(int i = 0; i < arr.length; i++){
            System.out.println(Arrays.toString(arr[i]));
        }

        //Doesn't fit the requirements of the task
        /* int[] tmp = arr[row1];
        arr[row1] = arr[row2];
        arr[row2] = tmp;
         */

        for(int i = 0; i < arr[row1].length; i++) {
            int tmp = arr[row1][i];
            arr[row1][i] = arr[row2][i];
            arr[row2][i] = tmp;
        }

        System.out.println("Result: ");
        for(int i = 0; i < arr.length; i++){
            System.out.println(Arrays.toString(arr[i]));
        }
    }
}
