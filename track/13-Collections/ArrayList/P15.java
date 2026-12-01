
import java.util.ArrayList;
import java.util.Collections;

public class P15 {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        System.out.println(al);
        Collections.swap(al, 0, 2);
        System.out.println(al);
    }
}
