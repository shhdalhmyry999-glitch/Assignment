package Assignment_1;

public class Q15_SearchCircular {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(1);
        Node n = new Node(2);
        h.next = n; n.next = h;

        int key = 2;
        Node t = h;
        do {
            if (t.data == key) {
                System.out.println("Found");
                return;
            }
            t = t.next;
        } while (t != h);

        System.out.println("Not Found");
    }
}

