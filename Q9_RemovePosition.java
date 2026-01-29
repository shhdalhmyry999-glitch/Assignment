package Assignment_1;

public class Q9_RemovePosition {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        h.next = new Node(2);
        h.next.next = new Node(3);

        int pos = 1;
        Node t = h;

        for (int i = 0; i < pos - 1; i++)
            t = t.next;

        t.next = t.next.next;

        while (h != null) {
            System.out.print(h.data + " ");
            h = h.next;
        }
    }
}
