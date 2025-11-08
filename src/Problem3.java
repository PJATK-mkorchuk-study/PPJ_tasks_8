import java.util.Scanner;

public class Problem3 {
    static void main(String[] args) {
        String[][] arr =
                { {"Kenya", "Nairobi"}, {"Rwanda", "Kigali"},
                        {"Gambia", "Banjul"}, {"Ghana", "Accra"},
                        {"Niger", "Niamey"}, {"Zambia", "Lusaka"} };

        Scanner sc = new Scanner(System.in);

        boolean isFound = false;
        System.out.print("Enter name of the country: ");
        String inputCountry = sc.nextLine();
        for(int i = 0; i < arr.length; i++){
             String country = arr[i][0];
            if(country.equalsIgnoreCase(inputCountry)) {
                isFound = true;
                String city = arr[i][1];
                System.out.println(city);
                break;
            }
        }
        if(!isFound) {
            System.out.println("Invalid country name");
        }

    }
}
