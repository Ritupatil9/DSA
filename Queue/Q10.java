package Queue;
import java.util.*;

//Deque :Double ended queue
//  addFirst()     addLast()   removeFirst() 
//  removeLast()   getFirst()  getLast()
//implementation using java collection framework
 public class Q10 {
    public static void main(String args[]){
        Deque<Integer> deque =new LinkedList<>();
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addLast(3);
        deque.addLast(4);
        System.out.println(deque);
        //deque.removeFirst();
        deque.removeLast();
        System.out.println(deque);
        System.out.println(deque.getFirst());
    }
}
