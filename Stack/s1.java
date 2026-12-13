package Stack;
import java.util.*;//stack using arraylist

public class s1 {
    static ArrayList<Integer> list =new ArrayList<>();
    public static boolean isEmpty(){
        return list.size()==0;
    }

    //push
    public static void push(int data){
        list.add(data);
    }
    //pop 
    public static int pop(){
        int top=list.get(list.size()-1);
        list.remove(list.size()-1);
        return top;
    }

    //peek
    public static int peek(){
        return list.get(list.size()-1);

    }

public static void main(String aargs[]){
    Stack S =new Stack();
    S.push(1);
    S.push(2);
    S.push(3);

    while(!S.isEmpty()){
        System.out.println (S.peek());
        S.pop();
    }
}
}