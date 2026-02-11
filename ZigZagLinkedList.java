package LinkedList;

// public class ZigZagLinkedList {

//      public static class Node { // creation of class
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




//     public void zigZag(){
//         //find mid
//         Node slow = head;
//         Node fast = head.next;
//         while (fast != null && fast.next != null) {
//             slow = slow.next;
//             fast= fast.next.next;
            
//         }
//         Node mid =  slow;

//         //reverse 2nd half---
//         Node curr = mid.next;
//         mid.next = null;
//         Node prev = null;
//         Node next;

//         while (curr != null) {
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
            
//         }

//         Node left = head;
//         Node right = prev;
//         Node nextL , nextR;

//         //alt merge - zig-zag merge---
//         while (left != null && right != null) {
//             nextL = left.next;
//             left.next = right;
//             nextR = right.next;
//             right.next = nextL;

//             left = nextL;
//             right = nextR;
            
//         }

//     }
//     public static void main(String[] args) {

//         ZigZagLinkedList ll = new ZigZagLinkedList();
//         ll.addFirst(5);
//         ll.addFirst(4);
//         ll.addFirst(3);
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.print();
//         ll.zigZag();;
//         ll.print();
        
//     }
// }









import java.util.*;
public class ZigZagLinkedList 
{
    
    public class Node {
        int data;
        Node next;
        
        public Node (int data){
            this.data = data;
            this.next = null;
        }
    }
    
    public static Node head;
    public static Node tail;
    
    public void addFirst(int data){
        Node newNode = new Node(data);
        
        if(head==null){
            head = tail= newNode;
             return;        
        }
        newNode.next = head;
         head = newNode;
    }
    
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
    public void zigzag(){
        Node slow = head;
        Node fast = head.next;
        
        while(fast!=null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        
        Node mid = slow;
        
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;
        
        while(curr!=null){
            next =curr.next;
            curr.next = prev;
            prev = curr; 
            curr = next;
        }
        Node left = head;
        Node right = prev;
        Node nextL, nextR;
        
        while(left!=null && right!= null){
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;
            
            
            left = nextL;
            right = nextR;
        }
    }
    
	public static void main(String[] args) {
    	ZigZagLinkedList ll = new ZigZagLinkedList();
		ll.addFirst(1);
		ll.addFirst(2);
		ll.addFirst(3);
		ll.addFirst(4);
		ll.addFirst(5);
		ll.addFirst(6);
		
	 System.out.println("Original List:");
        ll.print();

        ll.zigzag();

        System.out.println("Zigzag List:");
        ll.print();
	}
}
