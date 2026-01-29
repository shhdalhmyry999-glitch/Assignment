package Assignment_1;

public class Q7_SearchSingly {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node h = new Node(10);
        h.next = new Node(20);
        h.next.next = new Node(30);

        int key = 20;
        int pos = 1;

        while (h != null) {
            if (h.data == key) {
                System.out.println(pos);
                return;
            }
            h = h.next;
            pos++;
        }
        System.out.println(-1);
    }
}

