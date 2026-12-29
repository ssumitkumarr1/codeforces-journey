import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();

        boolean flag = true;

        for (int i=0; i<a.length() && flag; i++) {
            int x = a.charAt(i);
            int y = b.charAt(i);

            if (x <= 'Z') x += ('a' - 'A');
            if (y <= 'Z') y += ('a' - 'A');

            if (x > y) {
                System.out.println(1);
                flag = false;
            }
            else if (y > x) {
                System.out.println(-1);
                flag = false;
            }
        }
        if (flag) System.out.println(0);
    }
}
