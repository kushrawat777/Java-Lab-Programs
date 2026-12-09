import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Lab37_39_JDBCCRUD {
    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/java_lab",
                System.getenv().getOrDefault("MYSQL_USER", "root"),
                System.getenv().getOrDefault("MYSQL_PASSWORD", ""));
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Connection connection = getConnection()) {
            while (true) {
                System.out.println("\n1 Add\n2 Display\n3 Search\n4 Update\n5 Delete\n6 Exit");
                System.out.print("Choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1) {
                    add(scanner, connection);
                } else if (choice == 2) {
                    display(connection);
                } else if (choice == 3) {
                    search(scanner, connection);
                } else if (choice == 4) {
                    update(scanner, connection);
                } else if (choice == 5) {
                    delete(scanner, connection);
                } else if (choice == 6) {
                    break;
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        } catch (Exception e) {
            System.out.println("JDBC error: " + e.getMessage());
        }
    }

    private static void add(Scanner scanner, Connection connection) throws Exception {
        System.out.print("ID Name Course Marks: ");
        int id = scanner.nextInt();
        String name = scanner.next();
        String course = scanner.next();
        double marks = scanner.nextDouble();
        try (PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO Student(id, name, course, marks) VALUES (?, ?, ?, ?)")) {
            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setString(3, course);
            statement.setDouble(4, marks);
            System.out.println("Inserted: " + statement.executeUpdate());
        }
    }

    private static void display(Connection connection) throws Exception {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM Student");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                print(result);
            }
        }
    }

    private static void search(Scanner scanner, Connection connection) throws Exception {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM Student WHERE id = ?")) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    print(result);
                } else {
                    System.out.println("Not found.");
                }
            }
        }
    }

    private static void update(Scanner scanner, Connection connection) throws Exception {
        System.out.print("ID Marks: ");
        int id = scanner.nextInt();
        double marks = scanner.nextDouble();
        try (PreparedStatement statement = connection.prepareStatement(
                "UPDATE Student SET marks = ? WHERE id = ?")) {
            statement.setDouble(1, marks);
            statement.setInt(2, id);
            System.out.println("Updated: " + statement.executeUpdate());
        }
    }

    private static void delete(Scanner scanner, Connection connection) throws Exception {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        try (PreparedStatement statement = connection.prepareStatement(
                "DELETE FROM Student WHERE id = ?")) {
            statement.setInt(1, id);
            System.out.println("Deleted: " + statement.executeUpdate());
        }
    }

    private static void print(ResultSet result) throws Exception {
        System.out.println(result.getInt("id") + " " +
                result.getString("name") + " " +
                result.getString("course") + " " +
                result.getDouble("marks"));
    }
}
