
class Node {
    int val;
    Node prev;
    Node next;

    Node(int val) {
        this.val = val;
    }
}

public class Main {
    static Node createDLL() {
        Node head = null;
        Node tail = null;

        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node(i);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        return head;
    }

    static void printBothWays(Node head) {
        if (head == null) return;

        Node temp = head;
        Node tail = null;

        System.out.print("Start to end: ");
        while (temp != null) {
            System.out.print(temp.val + " ");
            tail = temp;
            temp = temp.next;
        }
        System.out.println();

        System.out.print("End to start: ");
        temp = tail;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = createDLL();
        printBothWays(head);
    }
}