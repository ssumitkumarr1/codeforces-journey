import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i=0; i<s.length(); i += 2) {
            int temp = Integer.parseInt(s.substring(i, i + 1));
            arr.add(temp);
        }
        Collections.sort(arr);
        for (int i=0; i<arr.size(); i++) {
            if (i == arr.size() - 1) {
                System.out.print(arr.get(i));
                break;
            }
            System.out.print(arr.get(i) + "+");
        }
    }
}
