import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        int min = Math.min(m, n);
        int max = Math.max(m, n);

        int ans = 0;

        while (min >= 2) {
            if (max >= 2) {
                ans += max;
            }
            min -= 2;
        }
        if (min == 1) {
            if (max >= 2) {
                ans += (max / 2);
            }
        }
        System.out.println(ans);
    }
}