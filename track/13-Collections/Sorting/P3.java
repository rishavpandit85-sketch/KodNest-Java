
import java.util.*;

public class P3 {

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
        List<Student> list = new ArrayList<>();
        list.add(new Student(103, "Meena", 88.5));
        list.add(new Student(101, "Anu", 92.0));
        list.add(new Student(102, "Ravi", 75.0));

        for (Student s : list) {
            System.out.println(s);
        }
    }
}
