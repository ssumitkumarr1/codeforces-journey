import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int b = sc.nextInt();
        int cnt = 0;
        while (l <= b) {
            l *= 3;
            b *= 2;
            cnt++;
        }
        System.out.println(cnt);
    }
}
