
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class P4 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/Kodnest";
        String user = "root";
        String pwd = "root";
        String sql = "insert into Employee values(?,?,?,?)";

        try (Scanner scan = new Scanner(System.in); Connection con = DriverManager.getConnection(url, user, pwd); PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("Enter id, Ename, Gender and salary : ");
            int id = scan.nextInt();
            String name = scan.next();
            String gender = scan.next();
            int salary = scan.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, salary);

            int nora = ps.executeUpdate();
            System.out.println(nora + " row(s) Inserted");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
