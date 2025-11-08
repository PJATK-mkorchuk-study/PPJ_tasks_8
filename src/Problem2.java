import java.util.Arrays;

public class Problem2 {
    static void main(String[] args) {
        int[][] arr = {
                {1,3,2},
                {3,4,8},
                {2,6,8},
                {1,8,5}
        };

        int savedSum = Integer.MIN_VALUE;
        int rowIndex = 0;
        for(int row = 0; row < arr.length; row++) {
            int sum = 0;
            for(int j = 0; j < arr[row].length; j++) {
                sum += arr[row][j];

                //System.out.println(arr[row][j]);
            }
            if(sum > savedSum) {
                savedSum = sum;
                rowIndex = row;
            }
        }
        System.out.println(rowIndex);
    }
}
