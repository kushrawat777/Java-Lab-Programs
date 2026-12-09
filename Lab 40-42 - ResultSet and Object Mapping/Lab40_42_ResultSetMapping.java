import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Lab40_42_ResultSetMapping {
    static class Student {
        int id;
        String name;
        String course;
        double marks;
    }

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java_lab",
                System.getenv().getOrDefault("MYSQL_USER", "root"),
                System.getenv().getOrDefault("MYSQL_PASSWORD", ""));
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT id, name, course, marks FROM Student")) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            List<Student> students = new ArrayList<>();
            while (result.next()) {
                Student student = new Student();
                student.id = result.getInt("id");
                student.name = result.getString("name");
                student.course = result.getString("course");
                student.marks = result.getDouble("marks");
                students.add(student);
            }
            for (Student student : students) {
                System.out.println(student.id + " " + student.name + " " +
                        student.course + " " + student.marks);
            }
        } catch (Exception e) {
            System.out.println("JDBC error: " + e.getMessage());
        }
    }
}
