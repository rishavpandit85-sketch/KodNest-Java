
import java.util.ArrayList;
import java.util.Collections;

public class P12 {

    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(30);
        al.add(40);
        al.add(10);
        al.add(20);
        al.add(50);
        System.out.println(al);
        Collections.sort(al);
        System.out.println("After sorting : ");
        System.out.println(al);

        ArrayList<String> al1 = new ArrayList();
        al1.add("Zooni");
        al1.add("Anu");
        al1.add("Banu");
        al1.add("Ravi");
        al1.add("Yuva");
        System.out.println(al1);
        Collections.sort(al1);
        System.out.println("After sorting...");
        System.out.println(al1);

        System.out.println(Collections.min(al));
        System.out.println(Collections.max(al));
    }
}
