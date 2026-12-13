import 

public class L1 {
    public static class Node{
        int data;
        //node is object of class node
        Node next;
    
//constructor of class node
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
   public static Node head;
   public static Node tail;
   public static int size;

 public void addFirst(int data){
    //step 1=create a new node
    Node newNode =new Node(data);
    size++;
    if(head==null){
        head=tail=newNode;
        return;
    }
    //step 2:newnode next=head
     newNode.next=head;
     //step 3: head-newnode
     head =newNode;

     }

     public void addLast(int data){
        //create a new node
        Node newNode =new Node(data);
        size++;
      if(head==null){
        head=tail=newNode;
        return;
          }
        tail.next =newNode;
        tail=newNode;

     }
     public void printLL(){
        if(head==null){
            System.out.println("linked list is empty!");
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
     }
      //add in the middle of linked list
     public void add(int idx,int data){
       if(idx==0){
           addFirst(data);
            return;
        }
        Node newNode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }

        //i=idx-1;temp -->prev
        newNode.next=temp.next;
        temp.next = newNode;
     }

     //remove first in LL=head
    public int remove1(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;     
        } else if(size==1){
            int val=head.data;
            head=tail=null;
            size--;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    } 
     //remove last node==tail
    public int removeLast(){
        if (size==0){
            System.out.println("LL is empty");
             return Integer.MIN_VALUE; 
        } else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        //prev: i=size-2
        Node prev=head;
        for(int i=0 ;i<size-2;i++){
           prev =prev.next;
        }
        int val =tail.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;


    }
    public int search(int key){
        Node temp=head;
         int i=0;
         while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
         }
         return -1;
    }
    
    //recursive search
    public int recursiveSearch(Node head,int key){
        //base case:not found
        if(head== null){
            return -1;
        }
        //base case:not found
        if(head.data == key){
            return 0;
        }

        int indx=recursiveSearch(head.next, key);

        if(indx==-1){
            return -1;
        }
        return indx+1;
    }

    public static void main(String args[]){
        L1 ll=new L1();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(3);
        ll.add(0,6);
        ll.printLL();  // 6 -> 2 -> 1 -> 3 -> null
        
        //int removedFirst = ll.remove1();
        //System.out.println("Removed from first: " + removedFirst);  // 6
        //ll.printLL();  // 2 -> 1 -> 3 -> null
        
       // int removedLast = ll.removeLast();
       // System.out.println("Removed from last: " + removedLast);   // 3
       // ll.printLL();  // 2 -> 1 -> null
       System.out.println(ll.search(6));
       int res=ll.recursiveSearch(head, 3);
       System.out.println(res);
    }
}
