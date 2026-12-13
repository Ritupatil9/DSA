package Stack;
import java.util.*;
//reverse a string using stack
//pop will be reverse
public class s5 {
    public static String reverseString(String str){
        Stack<Character> s =new Stack<>();
        int idx=0;
        while(idx<str.length()){
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder res =new StringBuilder(" ");
        while(!s.isEmpty()){
            char curr =s.pop();
            res.append(curr);
        }
        return res.toString();
    }
    
    //reverse a stack 
    //create new stack and pop from stack and store in new stack ==proble is space complecity increase
    //using recursion:
    
    
     public static void pushAtBottom(Stack<Integer> s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
         int top =s.pop();
         pushAtBottom(s, data);
         s.push(top);
    }
    public static void reverseStack(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int top =s.pop();
        reverseStack(s);
        pushAtBottom(s, top);
    }
         
    public static void main(String[] args) {
        String str ="Hello";
        String result =reverseString(str);
        System.out.println(result);

        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println("Before reverse: "+s);
        reverseStack(s);
        System.out.println("After reverse: "+s);
    }
}
