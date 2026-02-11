package LinkedList;

public class DeleteNthNodefromEnd {

    public static class Node { // creation of class
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    // creation fuction for Head and Tail
    public static Node head;
    public static Node tail;

    // public static int size;

    public void addFirst(int data) { // creation of function for addfirst
        // step1 = create a new node
        Node newNode = new Node(data);

        // base case
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step2 - newNode next = head
        newNode.next = head; // linke of nodes

        // step3 - head = newNode
        head = newNode;

    }

    // print funtion--

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;

        }
        System.out.println("null");
    }

    public void DeleteNthNodefromEnd(int n) {
        // calculate size
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;

        }
       //if we need delete first node
        if (n == sz) {
            head = head.next; // removefirst
            return;
        }

        // sz-n tak jana from starting
        //find previous node of the node to be deleted
        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while ((i < iToFind)) {
            prev = prev.next;
            i++;

        }
        //delete node
        prev.next = prev.next.next;
        return;
    }

    public static void main(String[] args) {
       // LinkedList ll = new LinkedList();
        DeleteNthNodefromEnd ll = new DeleteNthNodefromEnd();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.addFirst(3);
        ll.addFirst(6);

        ll.print();
        ll.DeleteNthNodefromEnd(3);
        ll.print();
    }
}
