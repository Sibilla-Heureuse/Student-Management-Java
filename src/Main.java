import java.util.*;

public class Main {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Map<Integer, String> students = new HashMap<>();

        try {
            manager.addStudent(students, 1, "Alice");
            manager.addStudent(students, 3, "Charlie");
            manager.addStudent(students, 2, "Bob");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            manager.addStudent(students, -5, "David");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            manager.addStudent(students, 4, "");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            students.put(5, null);   // manually adding null
            System.out.println("Added null value student.");
        } catch (NullPointerException e) {
            System.out.println("Error: Null key or value not allowed!");
        }

        System.out.println();

        manager.sortStudents(students);
        System.out.println();

        manager.searchStudent(students, 2);   // valid
        manager.searchStudent(students, 10);  // invalid

        System.out.println();

        manager.findStudentWithHighestId(students);
        manager.findStudentWithLowestId(students);

        System.out.println();

        manager.removeStudent(students, 3);   // valid
        manager.removeStudent(students, 100); // invalid
    }
}
