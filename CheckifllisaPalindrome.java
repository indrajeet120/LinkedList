package LinkedList;

public class CheckifllisaPalindrome {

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

    // Check palindrom---

    public Node findMid(Node head) { // helper fuctions
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next; // +1
            fast = fast.next.next; // +2step

        }
        return slow; // slow is mid

    }

    public boolean CheckPalindrome() {
        // base case
        if (head == null || head.next == null) {
            return true;
        }

        // step1 find mid
        Node midNode = findMid(head);

        // step 2- reverse 2nd half--
        Node prev = null;
        Node curr = midNode;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }

        Node right = prev; // right half head
        Node left = head;

        // Step3 - compaire left half and right half
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;

        }
        return true;

    }

    public static void main(String[] args) {
        CheckifllisaPalindrome ll = new CheckifllisaPalindrome();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(2);
        ll.addFirst(2);
        ll.print();
        
        System.out.println(ll.CheckPalindrome());
        

    }
}
