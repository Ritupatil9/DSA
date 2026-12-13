package Queue;
//ADD AND REMOVE =0(1) TIME COMPLEXITY
//IMPLEMENTATION USING LINKED LIST
public class Q3 {
     static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
     }

     static class Queue{
     static Node head=null;
     static Node tail=null;

     public static boolean isEmpty(){
        return head==null && tail==null;
     }

     public static void add(int data){
        Node newnode=new Node(data);
        //IF IT IS EMPTY LL
        if(head==null){
            head=tail=newnode;
            return;
        }else{
        tail.next=newnode;
        tail = newnode;
        }
     }
     public static int remove(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return -1;
        }
        int front =head.data;
        //SINGLE ELEMENT 
        if(tail==head){
          tail=head=null;
        }else{
            head=head.next;
        }
        return front;
     }


      public static int peek(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return -1;
        }
        return head.data;
      }
    }
    
    public static void main(String args[]){
         Queue q =new Queue();
         q.add(0);
         q.add(4);
         q.add(3);
         while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
         }
    }

}
