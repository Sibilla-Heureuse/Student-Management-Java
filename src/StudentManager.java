import java.util.*;
public class StudentManager {

    public void addStudent(Map<Integer, String > students, int studentId, String name){
        if(studentId <=0){
           throw new IllegalArgumentException("Error: student id can't be negative or zero");

        }
        if(name == null || name.trim().isEmpty() ){
            throw new IllegalArgumentException("Error: student name is required");

        }
        students.put(studentId, name);
        System.out.println("Added student: ID: "+ studentId +" Name :"+name);
    }

    public void sortStudents(Map<Integer, String > students){
        TreeMap<Integer, String > sorted = new TreeMap<>(students);
        System.out.println("Student sorted by ID:");
        for(Map.Entry<Integer, String> entry : sorted.entrySet() ){
            System.out.println("ID =" + entry.getKey()+ ", Name = " + entry.getValue());
        }

    }
    public void searchStudent(Map<Integer, String > students, int studentId){
        if(students.containsKey(studentId)){
            System.out.println("Student found with ID :" + studentId + ", Names : " + students.get(studentId));
        }
        else {
            System.out.println("Student not found!");
        }
    }

    public void removeStudent(Map<Integer, String> students, int studentId) {

        if (students.remove(studentId) != null) {
            System.out.println("Student removed with ID: " + studentId);
        } else {
            System.out.println("Student not found.");
        }
    }


    public void findStudentWithHighestId(Map<Integer, String> students) {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int maxId = Collections.max(students.keySet());
        System.out.println("Highest ID Student: ID = " + maxId +
                ", Name = " + students.get(maxId));
    }


    public void findStudentWithLowestId(Map<Integer, String> students) {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int minId = Collections.min(students.keySet());
        System.out.println("Lowest ID Student: ID = " + minId +
                ", Name = " + students.get(minId));
    }
}

