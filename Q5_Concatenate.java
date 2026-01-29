package Assignment_1;

public class Q5_Concatenate {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        a.next = new Node(2);

        Node b = new Node(3);
        b.next = new Node(4);

        Node head = a;
        while (head.next != null)
            head = head.next;
        head.next = b;

        head = a;
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
}
