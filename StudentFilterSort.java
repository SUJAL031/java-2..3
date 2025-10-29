import java.util.*;
//import java.util.stream.*;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " | Marks: " + marks;
    }
}

public class StudentFilterSort {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Sujal", 85),
            new Student("Riya", 72),
            new Student("Aman", 90),
            new Student("Neha", 78)
        );

        System.out.println("Students scoring above 75% (sorted by marks):");
        students.stream()
                .filter(s -> s.marks > 75)             // filter
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks)) // sort
                .map(s -> s.name)                      // map to names
                .forEach(System.out::println);         // display
    }
}
