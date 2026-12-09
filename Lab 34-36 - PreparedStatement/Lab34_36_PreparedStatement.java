import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Lab34_36_PreparedStatement {
    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/java_lab",
                System.getenv().getOrDefault("MYSQL_USER", "root"),
                System.getenv().getOrDefault("MYSQL_PASSWORD", ""));
    }

    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            try (PreparedStatement insert = connection.prepareStatement(
                    "INSERT INTO Student(id, name, course, marks) VALUES (?, ?, ?, ?)")) {
                insert.setInt(1, 102);
                insert.setString(2, "Ravi");
                insert.setString(3, "ECE");
                insert.setDouble(4, 82.0);
                System.out.println("Prepared insert rows: " + insert.executeUpdate());
            }

            try (PreparedStatement search = connection.prepareStatement(
                    "SELECT * FROM Student WHERE id = ?");
                 PreparedStatement update = connection.prepareStatement(
                    "UPDATE Student SET marks = ? WHERE id = ?")) {
                search.setInt(1, 102);
                update.setDouble(1, 85.0);
                update.setInt(2, 102);
                System.out.println("Updated rows: " + update.executeUpdate());

                try (ResultSet result = search.executeQuery()) {
                    while (result.next()) {
                        System.out.println(result.getInt("id") + ": " +
                                result.getString("name") + ", " +
                                result.getDouble("marks"));
                    }
                }
            }

            int fixedId = 102;
            try (java.sql.Statement statement = connection.createStatement();
                 ResultSet fixed = statement.executeQuery(
                         "SELECT * FROM Student WHERE id = " + fixedId)) {
                while (fixed.next()) {
                    System.out.println("String-concatenated fixed-data example: " +
                            fixed.getString("name"));
                }
            }
        } catch (Exception e) {
            System.out.println("JDBC error: " + e.getMessage());
        }
    }
}
