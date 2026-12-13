package Stack;
import java.util.*;

//using java collection framework
public class s3 {
   
    public static void main(String args[]){
   // Stack s =new Stack();
     Stack<Integer> s =new Stack<>();
    s.push(1);
    s.push(2);
    s.push(3);
   while(!s.isEmpty()) {
    System.out.println(s.peek());
    s.pop();
   }
}
}
