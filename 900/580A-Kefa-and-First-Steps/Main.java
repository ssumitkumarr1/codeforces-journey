import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prev = 0;
        int ans = -1;
        int cnt = 0;
        for (int i=0; i<n; i++) {
            int temp = sc.nextInt();
            if (temp >= prev) {
                cnt++;
                prev = temp;
            }
            else {
                cnt = 1;
                prev = temp;
            }
            ans = Math.max(ans, cnt);
        }
        System.out.println(ans);
    }
}
