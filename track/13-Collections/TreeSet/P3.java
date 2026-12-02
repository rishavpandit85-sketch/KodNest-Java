
import java.util.*;

public class P3 {

    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();
        tm.put(30, "Ravi");
        tm.put(10, "Kiran");
        tm.put(20, "Anu");
        // Sorted order
        System.out.println(tm);
        System.out.println("Adv_For");
        for (Map.Entry<Integer, String> entry : tm.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
