
import java.util.ArrayList;
import java.util.Iterator;

public class P10 {

    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(125);
        al.add(75);
        al.add(175);
        al.add(150);

        System.out.println(al);
        System.out.println(al.size());

        System.out.println("Using for loop");
        for (int i = 0; i <= al.size() - 1; i++) {
            System.out.print(al.get(i) + " ");
        }
        System.out.println();

        System.out.println("Using Adv_for loop");
        for (Object x : al) {
            System.out.print(x + " ");
        }
        System.out.println();

        System.out.println("Using iterator : ");
        Iterator itr = al.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
            // itr.remove();
        }
        System.out.println(al);
    }
}
