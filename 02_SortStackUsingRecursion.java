import java.util.Scanner;
import java.util.Stack;

public class SortStackUsingRecursion {
    static void sortedInsert(Stack<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }

        int top = stack.pop();
        sortedInsert(stack, value);
        stack.push(top);
    }

    static void sort(Stack<Integer> stack) {
        if (stack.isEmpty()) return;

        int value = stack.pop();
        sort(stack);
        sortedInsert(stack, value);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) stack.push(sc.nextInt());

        sort(stack);

        System.out.print("Sorted stack (top to bottom): ");
        while (!stack.isEmpty()) System.out.print(stack.pop() + " ");
        sc.close();
    }
}
