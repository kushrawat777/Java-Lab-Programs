import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Lab47_49_TransactionManagement {
    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/java_lab",
                System.getenv().getOrDefault("MYSQL_USER", "root"),
                System.getenv().getOrDefault("MYSQL_PASSWORD", ""));
    }

    public static void main(String[] args) {
        transfer(1, 2, 500.0);
        transfer(-1, 2, 100.0);
    }

    private static void transfer(int fromId, int toId, double amount) {
        Connection connection = null;
        try {
            connection = getConnection();
            connection.setAutoCommit(false);
            try (java.sql.Statement statement = connection.createStatement()) {
                statement.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS BankAccount (" +
                        "id INT PRIMARY KEY, balance DOUBLE)");
            }
            try (PreparedStatement debit = connection.prepareStatement(
                    "UPDATE BankAccount SET balance = balance - ? WHERE id = ?");
                 PreparedStatement credit = connection.prepareStatement(
                    "UPDATE BankAccount SET balance = balance + ? WHERE id = ?")) {
                debit.setDouble(1, amount);
                debit.setInt(2, fromId);
                credit.setDouble(1, amount);
                credit.setInt(2, toId);

                int debited = debit.executeUpdate();
                int credited = credit.executeUpdate();
                if (fromId <= 0 || debited != 1 || credited != 1) {
                    throw new SQLException("Transfer validation failed");
                }
                connection.commit();
                System.out.println("Transaction committed.");
            }
        } catch (Exception e) {
            if (connection != null) {
                try {
                    connection.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException rollbackError) {
                    System.out.println("Rollback error: " + rollbackError.getMessage());
                }
            }
            if (e instanceof SQLException sqlError) {
                System.out.println("SQL state: " + sqlError.getSQLState());
                System.out.println("Error code: " + sqlError.getErrorCode());
            }
            System.out.println("Exception: " + e.getMessage());
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Close error: " + e.getMessage());
                }
            }
        }
    }
}
