
import java.util.Scanner;

class Addition implements Runnable {

    @Override
    public void run() {
        System.out.println("Addition activity started...");
        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("Enter a :");
            int a = scan.nextInt();
            System.out.println("Enter b :");
            int b = scan.nextInt();
            int c = a + b;
            System.out.println("Addition Result is : " + c);
        }
        System.out.println("Addition activity completed...");
    }
}

class PrintNum implements Runnable {

    @Override
    public void run() {
        System.out.println("Printing num activity started...");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            if (!Pause.sleep(3000)) {
                return;
            }
        }
        System.out.println("Printing num activity completed...");
    }
}

class PrintChar implements Runnable {

    @Override
    public void run() {
        System.out.println("Printing char activity started...");
        for (char i = 'A'; i <= 'G'; i++) {
            System.out.println(i);
            if (!Pause.sleep(3000)) {
                return;
            }
        }
        System.out.println("Printing char activity completed...");
    }
}

class Pause {

    static boolean sleep(long ms) {
        try {
            Thread.sleep(ms);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}

public class P4 {

    public static void main(String[] args) {
        Addition ad = new Addition();
        PrintNum pn = new PrintNum();
        PrintChar pc = new PrintChar();

        Thread t1 = new Thread(ad);
        Thread t2 = new Thread(pn);
        Thread t3 = new Thread(pc);

        t1.start();
        t2.start();
        t3.start();
    }
}
