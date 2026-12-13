package Queue;
import java.util.*;
//implementation stack using deque
//In Stack we have top which is used for pop as well as push
// push = ADDLAST() pop = REMOVELAST()  peek = GETLAST()
public class Q11 {

    static class Stack{
        Deque<Integer> d =new LinkedList<>();
 
    public void push(int data){
        d.addLast(data);
    }

    public int pop(){
       return  d.removeLast();
    }

    public int peek(){
        return d.getLast();
    }
    }
    public static void main(String args[]){
       Stack s =new Stack<>();
       s.push (1);
       s.push(2);
       s.push(3);

       while(!s.isEmpty()){
        System.out.print(s.peek()+ " ");
        s.pop();
       }
       
    }
}
