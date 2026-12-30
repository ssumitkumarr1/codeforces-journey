import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int steps = 0;
        int[] jumps = {5, 4, 3, 2, 1};
        for (int i : jumps) {
            if (n / i > 0) {
                steps += (n / i);
                n %= i;
            }
        }
        System.out.println(steps);
    }
}
