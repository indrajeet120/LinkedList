package LinkedList;

//import java.util.LinkedList;
import java.util.*;

//creation of linkedlist
public class LinkedList {
    public static class Node {  //creation of class 
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    
        
    }
    //creation fuction for Head and Tail 
    public static Node head;
    public static Node tail;

    public static int size;// fuction for size of the ll


    //opration in linkedlist by creating a methds--

    // 1 => ADD FIRST OPRATIONS----  // tc - constant o(n)
    public void addFirst(int data){   //creation of function for addfirst
        //step1 = create a new node
        Node newNode = new Node(data);
         size++;
        //base case
        if(head == null){
            head = tail = newNode;
            return;
        }

        //step2 - newNode next = head
        newNode.next = head; // linke of nodes

        //step3 - head = newNode
        head = newNode;

    }



    // 2=> ADDLAST OPRATION  //TC - O(n)

    public void addLast(int data){
        Node newNode = new Node(data);
          
        size++; // define the size
        if(head == null){
            head = tail = newNode;
            return;
        }
         tail.next = newNode;
         tail = newNode;
    }

    //3 -> ADD IN THE MIDDLE----
    public void add(int idx, int data){
        if(idx ==0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);

        size++; //define the size

        Node temp = head;
        int i = 0;

        while (i < idx-1) {
            temp = temp.next;
            i++;
            
        }

        // i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }


    //4 -> TO REMOVE FIRST ---
    public int removeFirst(){
        //base case
        if(size==0){
            int val = head.data;
            head = tail = null;
            size = 0 ;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    //5 -> REMOVE LAST-------
    
    public int removelast(){
        //base case
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;

        }else if(size==1){
              int val = head.data;
              head = tail= null;
              size =0;
              return val;
        }

        //pre : i = size-2
        Node prev = head;
        for(int i =0; i<size-2; i++){
            prev = prev.next;

        }

        int val = prev.next.data; // tail ka data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }


    // TO PRINT A LINKEDLIST---
    public void print(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
            
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        
        //ll.print();
        ll.addFirst(1);
       // ll.print();
        ll.addFirst(2);
       // ll.print();
        ll.addLast(3);
        //ll.print();
        ll.addLast(4);
      //  ll.print();

        ll.add(2, 9);
        ll.print();
        //System.out.println(ll.size); //to print the size ll

        ll.removeFirst(); //remove the first element
        ll.print();

        ll.removelast();  //remove last element
        ll.print();
    }
}
