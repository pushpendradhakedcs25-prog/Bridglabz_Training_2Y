import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PairWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        Map<Integer, Integer> seen = new HashMap<>();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int needed = target - arr[i];

            if (seen.containsKey(needed)) {
                System.out.println("Pair: " + needed + " and " + arr[i]);
                found = true;
                break;
            }

            seen.put(arr[i], i);
        }

        if (!found) System.out.println("No pair found");
        sc.close();
    }
}
