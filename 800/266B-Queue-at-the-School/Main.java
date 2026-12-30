import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        String str = sc.next();
        StringBuilder s = new StringBuilder(str);
        while (t-- > 0) {
            for (int i=0; i<n - 1; i++) {
                if (s.charAt(i) == 'B' && s.charAt(i+1) == 'G') {
                    s.setCharAt(i, 'G');
                    s.setCharAt(i+1, 'B');
                    i++;
                }
            }
        }
        System.out.println(s);
    }
}
