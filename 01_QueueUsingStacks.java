import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class QueueUsingStacks {
    static class MyQueue {
        Deque<Integer> in = new ArrayDeque<>();
        Deque<Integer> out = new ArrayDeque<>();

        void enqueue(int value) {
            in.push(value);
        }

        int dequeue() {
            moveIfNeeded();
            if (out.isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return out.pop();
        }

        int peek() {
            moveIfNeeded();
            if (out.isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return out.peek();
        }

        boolean isEmpty() {
            return in.isEmpty() && out.isEmpty();
        }

        void moveIfNeeded() {
            if (out.isEmpty()) {
                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyQueue q = new MyQueue();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) q.enqueue(sc.nextInt());

        if (!q.isEmpty()) {
            System.out.println("Front: " + q.peek());
            System.out.print("Queue order: ");
            while (!q.isEmpty()) System.out.print(q.dequeue() + " ");
        } else {
            System.out.println("Queue is empty");
        }
        sc.close();
    }
}
