package LinkedList;

public class CheckcycleInLinkedList {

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


    //detection of cycle ---------
    public static boolean isCycle(){
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next; //+1
            fast = fast.next.next; //+2
            if(slow==fast){
                return true; //cycle exist
            }
            
        }
        return false; //cycle dose not exist
    }

    
    //REMOVE A CYCLE-------- // this code is vailid only when last node connected to the mid to form a cycle
    public static void removeCycle(){
        //detect a cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow){
                cycle = true;
                break;
            }
            
        }
        if ( cycle = false){
        return;
            
        }

        //find the meeting point of fast and slow--
        slow = head;
        Node prev = null; //last node 
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
            
        }

        //remove cycle -> last.next = null
        prev.next = null;
    }

    public static void main(String[] args) {
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head.next;

        System.out.println(isCycle());
        removeCycle();
        System.out.println(isCycle());

        
    }
}
