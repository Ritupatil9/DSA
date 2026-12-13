package Queue;
import java.util.*;
//Stack using 2 queues

//add in non empty queue

//remove from q1 add in q2 and return the last element do it for non empty queue till end
public class Q6 {
    static class Stack{
    static Queue<Integer> q1 =new LinkedList<>();
    static Queue<Integer> q2 =new LinkedList<>();
   
    public static boolean isEmpty(){
        return q1.isEmpty() && q2.isEmpty();
    }
  
    public static void push(int data){
        if(!q1.isEmpty()){
            q1.add(data);
        }else{
            q2.add(data);
        }
    }
    
    public static int pop(){
        if(isEmpty()){
            return -1;
        }
        int top=-1;
        //CASE 1 Q1 HAS ELEMENTS
        if(!q1.isEmpty()){
        while(!q1.isEmpty()){
           top =q1.remove();
           if(q1.isEmpty()){
            break;
           } 
           q2.add(top);
        }
        }else{
            //case 2 when q2 has elements
           while(!q2.isEmpty()){
            top=q2.remove();
            if(q2.isEmpty()){
                break;
            }
            q1.add(top);
           }
        }
        return top;
    }


    public static int peek(){
        int top=-1;
        if(!q1.isEmpty()){
        while(!q1.isEmpty()){
           top =q1.remove(); 
           q2.add(top);
        }
        }else{
            //case 2 when q2 has elements
           while(!q2.isEmpty()){
            top=q2.remove();
            q1.add(top);
           }
        }
        return top;
    }
    }
    public static void main(String[] args) {
        Stack s =new Stack();
        s.push(1);
        s.push(2);
        s.push(3 );
      
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}
