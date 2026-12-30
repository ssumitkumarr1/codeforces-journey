import java.io.FilterOutputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] gift = new int[n+1];
        for (int i=1; i<=n; i++) {
            gift[i] = sc.nextInt();
        }
        int[] answer = new int[n+1];
        for (int i=1; i<=n; i++) {
            answer[gift[i]] = i;
        }
        for (int i=1; i<=n; i++) {
            System.out.print(answer[i]+" ");
        }
    }
}
