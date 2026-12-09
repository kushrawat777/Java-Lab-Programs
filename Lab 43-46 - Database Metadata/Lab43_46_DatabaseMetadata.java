import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class Lab43_46_DatabaseMetadata {
    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            DatabaseMetaData database = connection.getMetaData();
            System.out.println("Database: " + database.getDatabaseProductName());
            System.out.println("Database version: " + database.getDatabaseProductVersion());
            System.out.println("JDBC driver: " + database.getDriverName());
            System.out.println("JDBC driver version: " + database.getDriverVersion());

            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(
                         "SELECT id, name, course, marks FROM Student");
                 ResultSet tables = database.getTables(
                         "java_lab", null, "Student", new String[]{"TABLE"})) {
                ResultSetMetaData metadata = result.getMetaData();
                System.out.println("Column count: " + metadata.getColumnCount());
                for (int i = 1; i <= metadata.getColumnCount(); i++) {
                    System.out.println(metadata.getColumnName(i) + " = " +
                            metadata.getColumnTypeName(i));
                }
                if (tables.next()) {
                    System.out.println("Table: " + tables.getString("TABLE_NAME") +
                            ", Schema: " + tables.getString("TABLE_SCHEM"));
                }
            }
        } catch (Exception e) {
            System.out.println("JDBC error: " + e.getMessage());
        }
    }

    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/java_lab",
                System.getenv().getOrDefault("MYSQL_USER", "root"),
                System.getenv().getOrDefault("MYSQL_PASSWORD", ""));
    }
}
