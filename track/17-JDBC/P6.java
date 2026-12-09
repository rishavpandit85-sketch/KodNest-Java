
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class P6 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/Kodnest?user=root&password=root";
        String sql = "update Employee set ename = ? where id = ?";

        try (Scanner scan = new Scanner(System.in); Connection con = DriverManager.getConnection(url); PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("Enter id to Update the name of the Employee");
            int id = scan.nextInt();
            System.out.println("Enter new Name : ");
            String newName = scan.next();

            ps.setString(1, newName);
            ps.setInt(2, id);

            int nora = ps.executeUpdate();
            System.out.println(nora + " row(s) Updated");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
