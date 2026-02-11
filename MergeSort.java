package LinkedList;

// public class MergeSort {  //tc O(nlogn)

//     public static class Node { // creation of class
//         int data;
//         Node next;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }

//     }

//     // creation fuction for Head and Tail
//     public static Node head;
//     public static Node tail;

//     public void addFirst(int data) { // creation of function for addfirst
//         // step1 = create a new node
//         Node newNode = new Node(data);

//         // base case
//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }

//         // step2 - newNode next = head
//         newNode.next = head; // linke of nodes

//         // step3 - head = newNode
//         head = newNode;

//     }

//     // print funtion--

//     public void print() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + "->");
//             temp = temp.next;

//         }
//         System.out.println("null");
//     }

//     // find mid
//     private Node getMid(Node head) {
//         Node slow = head;
//         Node fast = head;

//         while (fast != null && fast.next != null && fast.next.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;

//         }
//         return slow; // mid node
//     }

//     // merge two sorted ll
//     private Node merge(Node head1, Node head2) {
//         Node mergedLL = new Node(-1); // dummy node
//         Node temp = mergedLL;

//         while (head1 != null && head2 != null) {
//             if (head1.data <= head2.data) {
//                 temp.next = head1;
//                 head1 = head1.next;

//             } else {
//                 temp.next = head2;
//                 head2 = head2.next;

//             }
//             temp = temp.next;

//         }

//         while (head1 != null) {
//             temp.next = head1;
//             head1 = head1.next;
//             temp = temp.next;

//         }

//         while (head2 != null) {
//             temp.next = head2;
//             head2 = head2.next;
//             temp = temp.next;
//         }
//         return mergedLL.next;
//     }

//     public Node mergeSort(Node head) {
//         // base case : if listis empty or has only one node ,return head
//         if (head == null || head.next == null) {
//             return head;
//         }

//         // find mid
//         Node mid = getMid(head);

//         // left and right ms
//         Node rightHead = mid.next;
//         mid.next = null;
//         // recursive call
//         Node newLeft = mergeSort(head);
//         Node newRight = mergeSort(rightHead);

//         // merge sort halves
//         return merge(newLeft, newRight);
//     }

//     public static void main(String[] args) {
//         // LinkedList ll = new LinkedList();
//         MergeSort ll = new MergeSort();
//         ll.addFirst(1);
//         ll.addFirst(4);
//         ll.addFirst(3);
//         ll.addFirst(2);
//         ll.addFirst(5);
//         ll.addFirst(14);
//         ll.addFirst(0);
        
//         ll.print();
//         ll.head = ll.mergeSort(ll.head);
//         ll.print();
//     }
// }



import java.util.*;
public class MergeSort 
{
    public class Node {
        int data;
        Node next;
        
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    
    
    public static Node head;
    public static Node tail;
    
    
    
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public Node findmid(Node head){
        Node slow = head;
        Node fast = head.next;
        
        while(fast!= null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return slow;
    }
    
    public Node merge(Node head1, Node head2){
        Node mergell = new Node(-1);
        Node temp = mergell;
        
        while(head1!= null && head2 !=null){
            if(head1.data <= head2.data){
                temp.next = head1;
                head1= head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        
        while(head2!=null){
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        
        while(head1!=null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        
        return mergell.next;
    }
    
    public  Node mergeSort(Node head){
        if(head== null || head.next == null){
            return head;
        }
        Node mid = findmid(head);
        Node righth = mid.next;
        mid.next = null;
        
        Node newRH = mergeSort(head);
        Node newLh = mergeSort(righth);
        
        
        return merge(newLh,newRH);
        
    }

      public void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
	public static void main(String[] args) {
	   // LinkedList ll = new LinkedList();
        MergeSort ll = new MergeSort();
	    ll.addFirst(1);
	    ll.addFirst(2);
	    ll.addFirst(5);
	    ll.addFirst(9);
	    System.out.print(ll);
	   System.out.print("Original List: ");
        ll.printList(head);

        ll.head = ll.mergeSort(ll.head);

        System.out.print("Sorted List: ");
        ll.printList(head);
	}
}
