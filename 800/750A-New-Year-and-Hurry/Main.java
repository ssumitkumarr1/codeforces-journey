import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int time = (4*60) - k;
        int ans = 0;
        int i = 1;
        int curr = 5;
        while (ans < n && curr <= time) {
            ans++;
            curr += (++i*5);
        }
        System.out.println(ans);
    }
}
