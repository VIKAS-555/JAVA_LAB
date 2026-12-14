class Node {
    int val;
    Node prev;
    Node next;
}

public class main {
    static Node createDLL() {
        Node head = null;
        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node();
            newNode.val = i;
            if (head == null) {
                head = newNode;
            } else {
                Node temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
                newNode.prev = temp;
            }
        }
        return head;
    }
    static void printBothWays(Node head) {
    if (head == null) return;
    
    Node temp = head;
    System.out.print("Start to end: ");
    while (temp != null) {
        System.out.print(temp.val + " ");
        if (temp.next == null) {
            break;
        }
        temp = temp.next;
    }
    System.out.println();
    
    System.out.print("End to start: ");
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
            
        
    
