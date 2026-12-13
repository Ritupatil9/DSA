package Queue;
import java.util.*;
//Queue reversal using stack
//transfer all elements of queue in stack and then add that stack element in same queue
//TIME COMPLEXITY =O(N)
public class Q9 {
    public static void reverse(Queue<Integer > q){
         Stack<Integer> s =new Stack<>();
         while(!q.isEmpty()){
            s.push(q.remove());
         }

         while(!s.isEmpty()){
            q.add(s.pop());
         }
    }

    public static void reverse2(Queue<Integer> q ,int k ){
        Stack<Integer> s =new Stack<>();

        if (q == null || q.isEmpty() || k <= 0 || k > q.size()) {
            return q;
        }
        for(int i=0;i<k;i++){
            s.push(q.poll());
        }

        while(!s.isEmpty()){
            q.add(s.pop());
        }
        //move remaining element in queue to end of queue
        for(int i =0;i<q.size() -k ;i++){
            q.add(q.poll());
        }
    }
    public static void main(String[] args) {
        Queue<Integer> q  =new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        int k=3;
        reverse2(q,k);
        System.out.println(q);
    }
}
