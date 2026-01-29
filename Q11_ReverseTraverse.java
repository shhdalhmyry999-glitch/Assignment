package Assignment_1;

public class Q11_ReverseTraverse {

    static class Node {
        int data;
        Node next, prev;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        h.next = new Node(2); h.next.prev = h;
        h.next.next = new Node(3); h.next.next.prev = h.next;

        Node t = h;
        while (t.next != null) t = t.next;

        while (t != null) {
            System.out.print(t.data + " ");
            t = t.prev;
        }
    }
}

