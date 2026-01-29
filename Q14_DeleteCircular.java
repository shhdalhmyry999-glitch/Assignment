package Assignment_1;

public class Q14_DeleteCircular {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        Node n = new Node(2);
        h.next = n; n.next = h;

        h.next = h.next.next;

        Node t = h;
        do {
            System.out.print(t.data + " ");
            t = t.next;
        } while (t != h);
    }
}
