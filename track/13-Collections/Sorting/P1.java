
import java.util.*;

public class P1 {

    static class Student implements Comparable<Student> {

        int roll;
        String name;
        double marks;

        Student(int roll, String name, double marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public int compareTo(Student obj) {
            if (this.roll > obj.roll) {
                return 1;
            } else if (this.roll < obj.roll) {
                return -1;
            } else {
                return 0;
            }
            // short form: return this.roll - obj.roll;
            // descending: return obj.roll - this.roll;
        }

        @Override
        public String toString() {
            return roll + " " + name + " " + marks;
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> al = new ArrayList<>();
        al.add(new Student(11, "Amith", 80.5));
        al.add(new Student(13, "Rohit", 70.5));
        al.add(new Student(12, "Mohit", 60.5));

        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}
