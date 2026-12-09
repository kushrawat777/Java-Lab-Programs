import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Lab28_30_JDBCConnection {
    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/java_lab";
        String user = System.getenv().getOrDefault("MYSQL_USER", "root");
        String password = System.getenv().getOrDefault("MYSQL_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Student (" +
                    "id INT PRIMARY KEY, name VARCHAR(100), course VARCHAR(100), marks DOUBLE)");
            statement.executeUpdate(
                    "INSERT INTO Student VALUES (101, 'Asha', 'CSE', 88.5)");
            try (ResultSet result = statement.executeQuery("SELECT id, name, course, marks FROM Student")) {
                while (result.next()) {
                    System.out.println(result.getInt("id") + " " +
                            result.getString("name") + " " +
                            result.getString("course") + " " +
                            result.getDouble("marks"));
                }
            }
        } catch (Exception e) {
            System.out.println("JDBC error: " + e.getMessage());
        }
    }
}
