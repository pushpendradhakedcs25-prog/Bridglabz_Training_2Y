import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AllSubarraysWithZeroSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        Map<Long, List<Integer>> positions = new HashMap<>();
        positions.put(0L, new ArrayList<>());
        positions.get(0L).add(-1);

        long sum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (positions.containsKey(sum)) {
                for (int previous : positions.get(sum)) {
                    System.out.println("Subarray indices: " + (previous + 1) + " to " + i);
                    found = true;
                }
            }

            positions.putIfAbsent(sum, new ArrayList<>());
            positions.get(sum).add(i);
        }

        if (!found) System.out.println("No zero-sum subarray found");
        sc.close();
    }
}
