import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        Map<Integer, Boolean> present = new HashMap<>();

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            present.put(arr[i], true);
        }

        int longest = 0;

        for (int value : present.keySet()) {
            // A sequence starts where its previous number is absent.
            if (value == Integer.MIN_VALUE || !present.containsKey(value - 1)) {
                int current = value;
                int length = 1;

                while (current != Integer.MAX_VALUE && present.containsKey(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        System.out.println(longest);
        sc.close();
    }
}
