import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Lab31_33_JDBCOperations {
    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/java_lab",
                System.getenv().getOrDefault("MYSQL_USER", "root"),
                System.getenv().getOrDefault("MYSQL_PASSWORD", ""));
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Connection connection = getConnection()) {
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Course: ");
            String course = scanner.nextLine();
            System.out.print("Marks: ");
            double marks = scanner.nextDouble();

            try (PreparedStatement insert = connection.prepareStatement(
                    "INSERT INTO Student(id, name, course, marks) VALUES (?, ?, ?, ?)")) {
                insert.setInt(1, id);
                insert.setString(2, name);
                insert.setString(3, course);
                insert.setDouble(4, marks);
                System.out.println("Inserted rows: " + insert.executeUpdate());
            }

            try (PreparedStatement select = connection.prepareStatement(
                    "SELECT id, name, course, marks FROM Student");
                 ResultSet result = select.executeQuery()) {
                while (result.next()) {
                    System.out.println(result.getInt("id") + ", " +
                            result.getString("name") + ", " +
                            result.getString("course") + ", " +
                            result.getDouble("marks"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("JDBC error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
