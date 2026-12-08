
import java.util.ArrayList;
import java.util.Scanner;

public class P4 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String firstCity = sc.next();
            String secondCity = sc.next();

            ArrayList<String> cities = new ArrayList<>();
            cities.add(firstCity);
            cities.add(secondCity);

            System.out.println(cities);
        }
    }
}
