import java.util.Scanner;

public class CustomHashMap {
    static class MyHashMap {
        static class Node {
            int key;
            int value;
            Node next;

            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        private final Node[] buckets = new Node[10];

        private int index(int key) {
            return Math.floorMod(key, buckets.length);
        }

        void put(int key, int value) {
            int i = index(key);
            Node current = buckets[i];

            while (current != null) {
                if (current.key == key) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }

            Node node = new Node(key, value);
            node.next = buckets[i];
            buckets[i] = node;
        }

        Integer get(int key) {
            Node current = buckets[index(key)];

            while (current != null) {
                if (current.key == key) return current.value;
                current = current.next;
            }
            return null;
        }

        void remove(int key) {
            int i = index(key);
            Node current = buckets[i];
            Node previous = null;

            while (current != null) {
                if (current.key == key) {
                    if (previous == null) buckets[i] = current.next;
                    else previous.next = current.next;
                    return;
                }
                previous = current;
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyHashMap map = new MyHashMap();
        int operations = sc.nextInt();

        // Operations: 1 key value (put), 2 key (get), 3 key (remove)
        for (int i = 0; i < operations; i++) {
            int type = sc.nextInt();
            int key = sc.nextInt();

            if (type == 1) {
                int value = sc.nextInt();
                map.put(key, value);
            } else if (type == 2) {
                Integer value = map.get(key);
                System.out.println(value == null ? "Not found" : value);
            } else if (type == 3) {
                map.remove(key);
            } else {
                System.out.println("Invalid operation");
            }
        }
        sc.close();
    }
}
