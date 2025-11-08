import java.util.Arrays;

public class Problem5 {
    static void main(String[] args) {
        int[][][] opers = {
                {
                    {100, -50, 25},
                    {150, -300},
                    {300, -90, 100}
                },
                {
                    {90, -60, 250},
                    {300,20, -100}
                },
                {
                    {20, 50},
                    {300},
                    {20, -20, 40},
                    {100, -200}
                }
        };
        int customersCount = opers.length;
        int[] arr = new int[customersCount];

        for(int customerIndex = 0; customerIndex < customersCount; customerIndex++){
            for(int accountIndex = 0; accountIndex < opers[customerIndex].length; accountIndex++){
                for(int operationIndex = 0; operationIndex < opers[customerIndex][accountIndex].length; operationIndex++) {
                    int operationValue = opers[customerIndex][accountIndex][operationIndex];
                    arr[customerIndex] += operationValue;
                }
            }
        }

        System.out.println(Arrays.toString(arr));

    }
}
