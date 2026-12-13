package Queue;
import java.util.*;

//USING JAVA COLLECTION FRAMEWORK

public class Q4 {
    public static void main(String agrs[]){
        //Queue<Integer> q=new ArrayDeque<>();
        Queue<Integer> q = new LinkedList<>();//ArrayDeque
        //Queue is a interface we can not make its own class seither we can use arrayDeque or Linkedlist ro implement the queue using java collection framework
        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
