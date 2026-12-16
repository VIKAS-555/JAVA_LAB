import java.util.Scanner;

public class Q3 {
    static class Node {
        int val;
        Node next, prev;

        Node(int val) {
            this.val = val;
        }
    }

    static Node insertAfterK(Node head, int x, int p) {
        Node newNode = new Node(x);

        Node temp = head;
        for (int c = 0; c < p && temp != null; c++) {
            temp = temp.next;
        }

        if (temp != null) {
            Node nextNode = temp.next;
            newNode.next = nextNode;
            newNode.prev = temp;
            temp.next = newNode;
            if (nextNode != null) {
                nextNode.prev = newNode;
            }
        }
        return head;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            if (head == null || tail == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int p = sc.nextInt();
        sc.close();

        head = insertAfterK(head, x, p);

        Node temp = head;
        tail = null;
        while (temp != null) {
            System.out.print(temp.val + (temp.next != null ? " " : ""));
            tail = temp;
            temp = temp.next;
        }
        System.out.println();

        while (tail != null) {
            System.out.print(tail.val + (tail.prev != null ? " " : ""));
            tail = tail.prev;
        }
        System.out.println();
    }
}
