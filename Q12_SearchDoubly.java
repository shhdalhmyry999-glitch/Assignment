package Assignment_1;

public class Q12_SearchDoubly {

    static class Node {
        int data;
        Node next, prev;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(5);
        h.next = new Node(10); h.next.prev = h;

        int key = 10;
        while (h != null) {
            if (h.data == key) {
                System.out.println("Found");
                return;
            }
            h = h.next;
        }
        System.out.println("Not Found");
    }
}

