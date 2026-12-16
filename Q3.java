
class Node {
    int val;
    Node next, prev;
}

public class Main {
    static Node insertAfterK(Node head, int x, int p) {
        Node newNode = new Node();
        newNode.val = x;
        newNode.next = null;
        newNode.prev = null;

        Node temp = head;
        int c = 0;
        while (c++ < p && temp != null) temp = temp.next;

        if (temp != null) {
            Node nextNode = temp.next;
            newNode.next = nextNode;
            newNode.prev = temp;
            temp.next = newNode;
            if (nextNode != null) nextNode.prev = newNode;
        }
        return head;
    }

    public static void main(String[] args) {
        Node n1 = new Node(); n1.val = 10;
        Node n2 = new Node(); n2.val = 20;
        Node n3 = new Node(); n3.val = 40;
        Node n4 = new Node(); n4.val = 50;

        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;

        Node head = insertAfterK(n1, 30, 1);

        Node temp = head, tail = null;
        while (temp != null) {
            System.out.print(temp.val + " ");
            tail = temp;
            temp = temp.next;
        }
        System.out.println();

        while (tail != null) {
            System.out.print(tail.val + " ");
            tail = tail.prev;
        }
    }
}