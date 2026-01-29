package Assignment_1;

public class Q13_InsertCircular {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        h.next = h;

        Node n = new Node(2);
        n.next = h.next;
        h.next = n;

        Node t = h;
        do {
            System.out.print(t.data + " ");
            t = t.next;
        } while (t != h);
    }
}

