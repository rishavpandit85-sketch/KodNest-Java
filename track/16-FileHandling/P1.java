
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class P1 {

    public static void main(String[] args) throws IOException {
        String path1 = "C:\\June1\\input.txt";
        String path2 = "C:\\June1\\output.txt";

        try (FileInputStream fis = new FileInputStream(path1); FileOutputStream fos = new FileOutputStream(path2)) {

            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("File handling.....");
        }
    }
}
