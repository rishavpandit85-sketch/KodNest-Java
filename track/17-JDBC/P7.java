
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

// Topic: JDBC - Batch Processing with PreparedStatement
// Inserts multiple rows into the department table in one batch
public class P7 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/Kodnest?user=root&password=root";
        String sql = "insert into department values(?,?,?,?)";

        // try-with-resources: con, ps and scan are closed automatically
        try (Scanner scan = new Scanner(System.in); Connection con = DriverManager.getConnection(url); PreparedStatement ps = con.prepareStatement(sql)) {

            boolean running = true;
            while (running) {
                System.out.println("Enter 1 to insert OR 2 to exit : ");
                int choice = scan.nextInt();

                // enhanced (arrow) switch - no break needed, no fall-through
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter did, dname, dloc and noe : ");
                        ps.setInt(1, scan.nextInt());
                        ps.setString(2, scan.next());
                        ps.setString(3, scan.next());
                        ps.setInt(4, scan.nextInt());
                        ps.addBatch();                 // add this row to the batch
                    }
                    case 2 ->
                        running = false;         // stop the loop
                    default ->
                        System.out.println("Invalid choice......");
                }
            }

            int[] res = ps.executeBatch();             // run all queued inserts at once
            for (int i : res) {
                System.out.println(i + " row(s) Affected");
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }
}
