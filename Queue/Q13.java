package Queue;
import java.util.*;


public class Q13{
    static void binary(int N){
         Queue<String> q =new LinkedList<>();

         //add first binary no in queue
         q.add("1");

         for(int i=0;i<N ;i++){
            //we can use q.poll() instead of q.peek() and q.remove() both
            String s1=q.peek();
            q.remove();
            System.out.print(s1+" ");
            q.add(s1+"0");
            q.add(s1+"1");
            
         }
    }

    public static void main(String args[]){
        int N=5;
        binary(N);
    }
}