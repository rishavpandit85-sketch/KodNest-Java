
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class P3 {

    public static void main(String[] args) {

        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://127.0.0.1:3306/Kodnest";
        String user = "root";
        String pwd = "Root@123";
        String sql = "select * from student where id = ?";

        // Step 1: Load the driver
        try {
            Class.forName(dpath);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver not found: " + e.getMessage());
            return;
        }

        // Steps 2-4: Connect, prepare query, read result (all auto-closed)
        try (Scanner scan = new Scanner(System.in); Connection con = DriverManager.getConnection(url, user, pwd); PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter SID to fetch the Data: ");
            int uid = scan.nextInt();

            ps.setInt(1, uid);   // fills the ? with the entered ID

            try (ResultSet res = ps.executeQuery()) {
                if (res.next()) {
                    System.out.println(res.getInt(1) + " "
                            + res.getString(2) + " "
                            + res.getInt(3) + " "
                            + res.getString(4));
                } else {
                    System.out.println("Invalid SID: " + uid);
                }
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }
}
