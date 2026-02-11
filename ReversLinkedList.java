package LinkedList;

public class ReversLinkedList {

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

    public void reverse() { // tc o(n)
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        head = prev;

    }

    public static void main(String[] args) {
       // LinkedList ll = new LinkedList();
        ReversLinkedList ll = new ReversLinkedList();  //isko define karana padega
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.addFirst(6);
        ll.print();
        ll.reverse();
        ll.print();
        ;
    }
}
