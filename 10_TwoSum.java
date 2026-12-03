import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        Map<Integer, Integer> indices = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int needed = target - arr[i];

            if (indices.containsKey(needed)) {
                System.out.println(indices.get(needed) + " " + i);
                sc.close();
                return;
            }

            indices.put(arr[i], i);
        }

        System.out.println("No solution found");
        sc.close();
    }
}
