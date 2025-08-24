package Collection_Framework;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Sort {

    // Student class implementing Comparable (default sort by marks descending)
    static class Student implements Comparable<Student> {
        String name;
        int marks;

        public Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        // Default sort: descending by marks
        @Override
        public int compareTo(Student obj) {
            return obj.marks - this.marks;  
        }

        @Override
        public String toString() {
            return this.name + " " + this.marks;
        }
    }

    // Comparator to sort by name
    static class NameComparator implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return s1.name.compareTo(s2.name);
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("anu", 56));
        list.add(new Student("ram", 34));
        list.add(new Student("shiv", 67));

        // Sort by marks (default Comparable)
        Collections.sort(list);
        System.out.println("Sorted by marks (desc):");
        for (Student s : list) {
            System.out.println(s);
        }

        // Sort by name (using Comparator)
        Collections.sort(list, new NameComparator());
        System.out.println("\nSorted by name:");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
