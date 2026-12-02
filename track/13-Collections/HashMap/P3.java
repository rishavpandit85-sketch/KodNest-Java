
import java.util.HashMap;
import java.util.Scanner;

public class P3 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            HashMap<Integer, Integer> marks = new HashMap<>();

            for (int i = 0; i < 2; i++) {
                int roll = sc.nextInt();
                int mark = sc.nextInt();
                marks.put(roll, mark);
            }

            int target = sc.nextInt();
            int revised = sc.nextInt();

            marks.put(target, revised);

            System.out.println(marks.get(target));
            System.out.println(marks.size());
        }
    }
}
