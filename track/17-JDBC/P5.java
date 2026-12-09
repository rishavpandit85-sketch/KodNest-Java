
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class P5 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/Kodnest?user=root&password=root";
        String sql = "delete from Employee where id = ?";

        try (Scanner scan = new Scanner(System.in); Connection con = DriverManager.getConnection(url); PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("Enter ID to Delete the Record.");
            int id = scan.nextInt();

            ps.setInt(1, id);

            int nora = ps.executeUpdate();
            System.out.println(nora + " row(s) Deleted");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
