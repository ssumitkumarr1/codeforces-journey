import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int l = sc.nextInt();
        int m = sc.nextInt();
        int n = sc.nextInt();
        int d = sc.nextInt();
        int total = k * l * m * n;
        int ans = 0;
        boolean flag = true;
        if (k == 1 || l == 1 || m == 1 || n == 1) flag = false;
        for (int i=2; i<=d; i++) {
            if (i%k == 0 || i%l == 0 || i%m == 0 || i%n == 0) {
                ans++;
            }
        }
        System.out.println(flag ? ans : d);
    }
}
