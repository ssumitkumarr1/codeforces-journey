import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(new ArrayList<>());
        arr.add(new ArrayList<>());
        arr.add(new ArrayList<>());
        for (int i=0; i<n; i++) {
            int temp = sc.nextInt();
            arr.get(temp-1).add(i+1);
        }
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        int limit = Math.min(arr.get(0).size(), Math.min(arr.get(1).size(), arr.get(2).size()));
        for (int i=0; i<limit; i++) {
            ans.add(new ArrayList<>());
            for (int j=0; j<3; j++) {
                ans.getLast().add(arr.get(j).get(i));
            }
        }
        if (limit == 0) {
            System.out.println(0);
        }
        else {
            System.out.println(limit);
            for (ArrayList<Integer> temp : ans) {
                for (int i : temp) {
                    System.out.print(i+" ");
                }
                System.out.println();
            }
        }
    }
}
