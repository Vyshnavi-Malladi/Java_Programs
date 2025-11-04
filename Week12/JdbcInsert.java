import java.sql.*;

public class JdbcInsert {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "password";
        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement("INSERT INTO students(id,name,age) VALUES(?,?,?)")) {
            ps.setInt(1, 1);
            ps.setString(2, "Alice");
            ps.setInt(3, 21);
            int rows = ps.executeUpdate();
            System.out.println("Inserted rows: " + rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
