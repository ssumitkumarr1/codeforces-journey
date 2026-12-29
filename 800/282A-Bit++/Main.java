import java.util.Scanner;

public class Main {
    public static int help(String s) {
        if (s.equals("++X") || s.equals("X++")) return 1;
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tstca = sc.nextInt();
        int answer = 0;
        while (tstca-- > 0) {
            String s = sc.next();
            answer += help(s);
        }
        System.out.println(answer);
    }
}