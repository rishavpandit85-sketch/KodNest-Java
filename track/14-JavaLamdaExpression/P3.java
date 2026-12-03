
import java.util.Scanner;

@FunctionalInterface
interface NumberOperation {

    int apply(int number);
}

public class P3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        NumberOperation doubler = x -> x * 2;
        System.out.println(doubler.apply(n));
    }
}
