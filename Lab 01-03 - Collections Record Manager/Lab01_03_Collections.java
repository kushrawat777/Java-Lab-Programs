import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Lab01_03_Collections {
    static class Student {
        int rollNo;
        String name;
        double marks;

        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return "Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks;
        }
    }

    static class RecordManager {
        private final List<Student> students = new ArrayList<>();
        private final HashSet<String> uniqueIds = new HashSet<>();
        private final HashMap<Integer, Student> studentMap = new HashMap<>();

        void add(Student student) {
            String key = student.rollNo + ":" + student.name;
            if (uniqueIds.add(key)) {
                students.add(student);
                studentMap.put(student.rollNo, student);
                System.out.println("Added.");
            } else {
                System.out.println("Duplicate record.");
            }
        }

        void display() {
            if (students.isEmpty()) {
                System.out.println("No records.");
            } else {
                students.forEach(System.out::println);
            }
        }

        Student search(int rollNo) {
            return studentMap.get(rollNo);
        }

        void update(int rollNo, String name, double marks) {
            Student student = studentMap.get(rollNo);
            if (student == null) {
                System.out.println("Student not found.");
                return;
            }
            student.name = name;
            student.marks = marks;
            System.out.println("Updated.");
        }

        void delete(int rollNo) {
            Student student = studentMap.remove(rollNo);
            if (student == null) {
                System.out.println("Student not found.");
            } else {
                students.remove(student);
                uniqueIds.remove(student.rollNo + ":" + student.name);
                System.out.println("Deleted.");
            }
        }

        void sortByMarks() {
            students.sort(Comparator.comparingDouble(s -> s.marks));
        }
    }

    public static void main(String[] args) {
        RecordManager manager = new RecordManager();
        manager.add(new Student(101, "Asha", 88));
        manager.add(new Student(102, "Ravi", 76));
        manager.add(new Student(103, "Neha", 91));

        System.out.println("Initial records:");
        manager.display();
        System.out.println("\nSearch roll 102: " + manager.search(102));
        manager.update(102, "Ravi Kumar", 82);
        manager.sortByMarks();
        System.out.println("\nSorted by marks:");
        manager.display();
        manager.delete(101);
        System.out.println("\nFinal records:");
        manager.display();
    }
}
