package Queue;
import java.util.*;
//Implement queue using dequeu

//add==addLat()  remove==removeFirst() peek==getFirst()

public class Q12 {
    static class Queue{
            Deque<Integer> q = new LinkedList<>();

    public void add(int data){
        q.addLast(data);
    }
    public int remove(){
      return   q.removeFirst();
    }

    public int peek(){
        return q.getFirst();
    }
    }
    public static void main(String args[]){
        Queue que =new Queue();
          que.add(1);
          que.add(2);
          que.add(3);
          System.out.println(que.peek());
            }

}
