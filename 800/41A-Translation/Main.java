import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();

        if (s1.length() != s2.length()) System.out.println("NO");
        else {
            int j=s2.length()-1;
            boolean flag = true;
            for (int i=0; i<s1.length(); i++) {
                if (s1.charAt(i) != s2.charAt(j)) {
                    System.out.println("NO");
                    flag = false;
                    break;
                }
                j--;
            }
            if (flag) System.out.println("YES");
        }
    }
}
