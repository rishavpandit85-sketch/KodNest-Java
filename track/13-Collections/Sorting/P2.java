
import java.util.*;

public class P2 {

    // Target class should not be modified....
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

    static class SortByRoll implements Comparator<Student> {

        @Override
        public int compare(Student a, Student b) {
            return Integer.compare(a.roll, b.roll);
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> al = new ArrayList<>();
        al.add(new Student(11, "Amith", 80.5));
        al.add(new Student(13, "Rohit", 70.5));
        al.add(new Student(12, "Mohit", 60.5));

        System.out.println(al);
        Collections.sort(al, new SortByRoll());
        System.out.println(al);
    }
}
