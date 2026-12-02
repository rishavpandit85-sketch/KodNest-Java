
import java.util.HashMap;
import java.util.Scanner;

public class P4 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            int n = sc.nextInt();
            HashMap<Integer, String> students = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int roll = sc.nextInt();
                String name = sc.next();
                students.put(roll, name);
            }

            int target = sc.nextInt();

            if (students.containsKey(target)) {
                System.out.println(students.get(target));
            } else {
                System.out.println("NOT FOUND");
            }
        }
    }
}
