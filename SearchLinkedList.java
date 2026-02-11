package LinkedList;

import java.security.Key;
import java.util.*;

import org.w3c.dom.Node;

//Search for a key in a linkedlist . return the position where it is found if not found , retur -1.
public class SearchLinkedList {
    public static class Node { // creation of class
        int data;
        Node next;

        public Node(int data) { // constructor
            this.data = data;
            this.next = null;
        }

    }

    // creation fuction for Head and Tail
    public static Node head;
    public static Node tail;

    public static int size;// fuction for size of the ll

    public void addFirst(int data) { // creation of function for addfirst
        // step1 = create a new node
        Node newNode = new Node(data);
        size++;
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

    // search ll
    public int itrSearch(int key) {   //time complexity  o(n)
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) { // key found
                return i;

            }
            temp = temp.next;
            i++;
        }

        // key not found
        return -1;
    }


    //search ll by recursive way---  tc - o(n) , sc- o(n)
    public int helper(Node head, int key){
        if(head==null){
            return -1;
        }

        if(head.data == key){
            return 0;

        }
        int idx = helper(head.next, key);
        if(idx== -1){
            return -1;
        }

        return idx+1;
    }

    public int recSearch(int key){
        return helper(head, key);
    }

    public static void main(String[] args) {
        //LinkedList ll = new LinkedList();
        SearchLinkedList ll = new SearchLinkedList();
        ll.addFirst(1);
        ll.addFirst(9);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(7);
        ll.print();

        //System.out.println(ll.itrSearch(3));
        System.out.println(ll.recSearch(4));
    }

}


