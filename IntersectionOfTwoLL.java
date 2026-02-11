package LinkedList;
import java.util.*;
// public class IntersectionOfTwoLL {
    

//      public static class Node {
//         int data;
//         Node next;
        
//         public Node (int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
    
//     public static Node head;
//     public static Node tail;
    
//     public static Node getcommon(Node head1,Node head2){
//         while(head1!=null && head2!=null){
//             if(head1== head2){
//                 return head1;
               
//             }
//              head1 = head1.next;
//             head2 = head2.next;
//         }
//         return head2;
//     }
    
// 	public static void main(String[] args) {
	    
// 	    Node common = new Node(6);
// 	    common.next = new Node(7);
// 	    Node head1 = new Node(4);
// 	    head1.next = new Node(5);
// 	    head1.next.next = common;
	    
// 	    Node head2 = new Node(1);
// 	    head2.next = new Node(2);
// 	    head2.next.next = new Node(3);
// 	    head2.next.next.next = common;
// 	 Node inter = getcommon(head1, head2);
// if (inter != null)
//     System.out.println("Intersection Node: " + inter.data);
// else
//     System.out.println("No Intersection Found");

// 	}
// }

    

public class IntersectionOfTwoLL {

    

    // Node class
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Function to delete N nodes after every M nodes
    static void deleteNAfterM(Node head, int M, int N) {
        Node curr = head;
        while (curr != null) {
            // Step 1: Skip M nodes
            for (int i = 1; i < M && curr != null; i++) {
                curr = curr.next;
            }

            // If we've reached the end, break
            if (curr == null) {
                break;
            }

            // Step 2: Delete next N nodes
            Node temp = curr.next;
            for (int i = 1; i <= N && temp != null; i++) {
                temp = temp.next;
            }

            // Connect current node to the node after deleted nodes
            curr.next = temp;

            // Move current to next retained node
            curr = temp;
        }
    }

    // Function to print the linked list
    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Driver code
    public static void main(String[] args) {
        
        Node head1 = new Node(1);
        head1.next = new Node(2);
        head1.next.next = new Node(3);
        head1.next.next.next = new Node(4);
        head1.next.next.next.next = new Node(5);
        head1.next.next.next.next.next = new Node(6);
        head1.next.next.next.next.next.next = new Node(7);
        head1.next.next.next.next.next.next.next = new Node(8);

        System.out.println("Original List:");
        printList(head1);
        deleteNAfterM(head1, 2, 2);
        System.out.println("After deleting N=2 nodes after every M=2 nodes:");
        printList(head1);

        System.out.println();

       
    }
}

