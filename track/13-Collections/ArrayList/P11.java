
import java.util.ArrayList;
import java.util.ListIterator;

public class P11 {

    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        System.out.println("ListIterator.......");

        ListIterator lit = al.listIterator();

        while (lit.hasNext()) {
            System.out.print(lit.next() + " ");
        }

        System.out.println();
        System.out.println("Backward.....");

        while (lit.hasPrevious()) {
            System.out.print(lit.previous() + " ");
        }
    }
}
