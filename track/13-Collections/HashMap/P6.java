
import java.util.*;

public class P6 {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();
        lhm.put(30, "Ravi");
        lhm.put(10, "Kiran");
        lhm.put(20, "Anu");
        // Insertion order
        System.out.println(lhm);
        System.out.println("Adv_For");
        for (Map.Entry<Integer, String> entry : lhm.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
