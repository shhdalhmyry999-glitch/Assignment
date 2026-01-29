package Assignment_1;

public class Q6_RotateList {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        h.next = new Node(2);
        h.next.next = new Node(3);

        int k = 1;

        Node t = h;
        int len = 1;
        while (t.next != null) { t = t.next; len++; }
        t.next = h;

        for (int i = 0; i < len - k; i++)
            t = t.next;

        h = t.next;
        t.next = null;

        while (h != null) {
            System.out.print(h.data + " ");
            h = h.next;
        }
    }
}

