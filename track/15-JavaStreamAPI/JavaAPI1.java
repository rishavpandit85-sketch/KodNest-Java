
import java.util.ArrayList;

public class JavaAPI1 {

    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(45);
        marks.add(80);
        marks.add(35);
        marks.add(90);
        marks.add(60);
        System.out.println(marks); // [45, 80, 35, 90, 60]

        marks.stream()
                .map(mark -> mark + 5)
                .forEach(mark -> System.out.println(mark));

        System.out.println(marks); // unchanged
    }
}
