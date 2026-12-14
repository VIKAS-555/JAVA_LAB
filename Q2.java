public static void main(String[] args) {
        int n = 3;
        int[] initialValues = {20, 30, 40};
        int x = 10;
        int y = 50;

        Node head = null;
        Node tail = null;

        for (int val : initialValues) {
            Node newNode = new Node(val);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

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