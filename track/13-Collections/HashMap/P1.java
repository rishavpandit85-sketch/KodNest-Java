
import java.util.*;

public class P1 {

    static class Student {

        int roll;
        String name;
        double marks;

        Student(int roll, String name, double marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return roll + " " + name + " " + marks;
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(11, "Amith", 87.5);
        Student s2 = new Student(12, "Sumith", 68.5);
        Student s3 = new Student(13, "Rohith", 78.5);

        HashMap<Integer, Student> hm = new HashMap<>();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);

        System.out.println(hm);

        System.out.println("Keys");
        Iterator<Integer> itr1 = hm.keySet().iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }

        System.out.println("Values....");
        Iterator<Student> itr2 = hm.values().iterator();
        while (itr2.hasNext()) {
            System.out.println(itr2.next());
        }

        System.out.println("Key_Values....");
        Iterator<Map.Entry<Integer, Student>> itr3 = hm.entrySet().iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());
        }

        System.out.println(hm.get(1));
        System.out.println(hm.containsKey(20));
        System.out.println(hm.get(20));
    }
}
