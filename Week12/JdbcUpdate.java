import java.sql.*;

public class JdbcUpdate {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "password";
        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement("UPDATE students SET age=? WHERE id=?")) {
            ps.setInt(1, 22);
            ps.setInt(2, 1);
            int rows = ps.executeUpdate();
            System.out.println("Updated rows: " + rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
