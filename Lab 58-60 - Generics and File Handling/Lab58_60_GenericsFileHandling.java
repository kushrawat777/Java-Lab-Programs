import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Lab58_60_GenericsFileHandling {
    static class Box<T> {
        private T value;

        void store(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    static class Student {
        int id;
        String name;
        double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return id + "," + name + "," + marks;
        }
    }

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.store("Generic String");
        Box<Integer> integerBox = new Box<>();
        integerBox.store(42);
        Box<Student> studentBox = new Box<>();
        studentBox.store(new Student(101, "Asha", 88));
        System.out.println(stringBox.get());
        System.out.println(integerBox.get());
        System.out.println(studentBox.get());

        Path input = Paths.get("students.csv");
        Path output = Paths.get("updated_students.csv");
        try {
            if (!Files.exists(input)) {
                try (BufferedWriter writer = Files.newBufferedWriter(
                        input, StandardCharsets.UTF_8)) {
                    writer.write("101,Asha,88.0");
                    writer.newLine();
                    writer.write("102,Ravi,76.5");
                    writer.newLine();
                    writer.write("103,Neha,91.0");
                    writer.newLine();
                }
            }

            List<Student> students = new ArrayList<>();
            try (BufferedReader reader = Files.newBufferedReader(
                    input, StandardCharsets.UTF_8)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");
                    if (values.length != 3) {
                        System.out.println("Invalid CSV record: " + line);
                        continue;
                    }
                    try {
                        int id = Integer.parseInt(values[0].trim());
                        String name = values[1].trim();
                        double marks = Double.parseDouble(values[2].trim());
                        students.add(new Student(id, name, marks));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid numeric data: " + line);
                    }
                }
            }

            updateStudent(students, 102, 82.0);
            searchStudent(students, 103);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    output, StandardCharsets.UTF_8)) {
                for (Student student : students) {
                    writer.write(student.toString());
                    writer.newLine();
                }
            }
            System.out.println("Read " + students.size() + " records.");
            System.out.println("Updated CSV written to " + output.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    private static void searchStudent(List<Student> students, int id) {
        for (Student student : students) {
            if (student.id == id) {
                System.out.println("Search result: " + student);
                return;
            }
        }
        System.out.println("Student not found: " + id);
    }

    private static void updateStudent(List<Student> students, int id, double marks) {
        for (Student student : students) {
            if (student.id == id) {
                student.marks = marks;
                return;
            }
        }
    }
}
