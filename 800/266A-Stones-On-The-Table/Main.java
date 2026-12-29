import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int answer = 0;
        char ch = s.charAt(0);
        int i = 1;
        while (i < n) {
            if (ch == s.charAt(i)) {
                answer++;
            }
            else {
                ch = s.charAt(i);
            }
            i++;
        }
        System.out.println(answer);
    }
}
