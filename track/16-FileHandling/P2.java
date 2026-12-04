
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class P2 {

    public static void main(String[] args) {
        String path1 = "C:\\June1\\input.txt";
        String path2 = "C:\\June1\\output.txt";
        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
            System.out.println("Successfull.......");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException e2) {
                System.out.println("Close error: " + e2.getMessage());
            }
        }
    }
}
