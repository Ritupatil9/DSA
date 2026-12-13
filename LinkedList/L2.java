package LinkedList;
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

public class L2 {
    public static Node tail;
    public static Node head;
 
   public static void deletefromend(int n){
    int sz=0;
    Node temp =head;
    while(temp!=null){
        temp = temp.next;
        sz++;
    }
    if(n==sz){
        head=head.next;//remove first
        return ;
    }
        //size-n
        int i=1;
        int indx=sz-n;
        Node prev =head;
        while(i<indx){
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;
    
    }
    //slow-fast concept
    //revese half LL
     
  public static void palindrome(){

  }


    public static void reverse(){
        Node prev = null;
        Node curr = tail=head;
        Node next;

        while(curr != null){
            //4 steps
            next =curr.next;
            curr.next=prev;
            prev =curr;
            curr =next;
        }
        head = prev;

    }

    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
            
        printLL(head);
        reverse();
        printLL(head);
      deletefromend(2);
      printLL(head);
    }
}
