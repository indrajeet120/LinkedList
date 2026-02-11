package LinkedList;

public class LinkedListMain {

    //creation of node class
    public static class Node{
        int data;
        Node next;
        int  size;
    

      public Node (int data){  //constructor for node
       this.data = data;
       this.next = null; 
       this.size= 0;
      }   
        
    }

    public static Node head;
    public static Node tail;
    public static int size;

    //addfirst ll
    public void addFirst(int data){
        //step1= create new node
        Node newNode = new Node(data);
        if(head== null){
            head = tail= newNode;
            return;
        }
        //step2- newNode next = head
        newNode.next= head; // link

        //step3 - head = newNode
        head= newNode;
    }

    //addlast ll----
    public void addLast(int data){
        //step1 = creation new node
        Node newNode = new Node(data);
        
        if(head==null){
            head=tail= newNode;
            return;
        }
        //step2 
        tail.next= newNode;

        tail = newNode;

        newNode.next= null;
    }



    //addmid---
    public void add(int data,int idx){
        Node newNode = new Node(data);
        Node temp = head;
        int i =0;
    

        while(i<idx-1){
        temp = temp.next;
        i++;
        }

        //i = idx-1; temp -> prev
        newNode = temp.next;
        temp.next= newNode;
    }
  

    public void print(){
        if(head== null){
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
            
        }
        System.out.println();
    }


    //remove first----
    public int removeFirst(){

        if( size == 0 ){

            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        } else if( size == 1 ){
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

 // remove last ----
 public int removeLast(){
    if(size==0){
        System.out.println("LL is empty");
        return Integer.MIN_VALUE;
    }else if(size == 1){
        int val = head.data;
        head = tail = null;
        size = 0;
        return val;

    }

    //prev : i = size-2
    Node prev = head;
    for(int i=0; i<size-2; i++){
        prev = prev.next;
    }

    int val = prev.next.data;  //tail.data
    prev.next = null;
    tail = prev;
    size--;
    return val;
 }
    

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        ll.add(2, 9);
        ll.print();
        ll.removeFirst();
        ll.print();
        ll.removelast();
        ll.print();
        
        
    }
}
