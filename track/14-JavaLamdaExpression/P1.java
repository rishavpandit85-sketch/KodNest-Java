
public class P1 {

    public static void main(String[] args) {
        ProgramInterface p = (a, b) -> {
            System.out.println("Inside disp1");
        };
        p.disp1(10, 20);
    }
}
