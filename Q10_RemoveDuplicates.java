package Assignment_1;
public class Q10_RemoveDuplicates {

    static class Node {
        int data;
        Node next, prev;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        h.next = new Node(2); h.next.prev = h;
        h.next.next = new Node(2); h.next.next.prev = h.next;

        for (Node c = h; c != null; c = c.next)
            for (Node n = c.next; n != null; n = n.next)
                if (c.data == n.data) {
                    n.prev.next = n.next;
                    if (n.next != null) n.next.prev = n.prev;
                }

        while (h != null) {
            System.out.print(h.data + " ");
            h = h.next;
        }
    }
}
