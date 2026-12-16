import java.util.Scanner;

public class Q2 {
    static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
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
        int y = sc.nextInt();
        sc.close();

        Node frontNode = new Node(x);
        if (head == null) {
            head = tail = frontNode;
        } else {
            frontNode.next = head;
            head.prev = frontNode;
            head = frontNode;
        }

        Node backNode = new Node(y);
        if (tail == null) {
            head = tail = backNode;
        } else {
            backNode.prev = tail;
            tail.next = backNode;
            tail = backNode;
        }

        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val + (curr.next != null ? " " : ""));
            curr = curr.next;
        }
        System.out.println();

        curr = tail;
        while (curr != null) {
            System.out.print(curr.val + (curr.prev != null ? " " : ""));
            curr = curr.prev;
        }
        System.out.println();
    }
}
