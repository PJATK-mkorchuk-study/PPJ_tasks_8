import java.util.Arrays;

public class Problem1 {
    static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 4},
                {1, 2, 3, 4}};
        int sum = 0;

        int column = arr[0].length - 1;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i][column];
        }
        System.out.println(sum + " ");
    }
}
