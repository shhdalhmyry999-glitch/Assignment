package Assignment_1;

public class Q8_FindIndex {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(5);
        h.next = new Node(10);
        h.next.next = new Node(15);

        int index = 0;
        int key = 10;

        while (h != null) {
            if (h.data == key) {
                System.out.println(index);
                return;
            }
            h = h.next;
            index++;
        }
        System.out.println(-1);
    }
}

