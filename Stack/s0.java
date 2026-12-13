package Stack;
//stack usin arrays
public class s0 {
    
     int top =-1;
    int st[] = new int[100];
    public void push(int x){
        if(top==st.length-1){
            System.out.println("stack overflow");
            return;
        }
        top=top+1;
        st[top] = x;
    }

    public int peek(){
        if(top==-1){
            System.out.println("stack underflow");
            return -1;
        }
        //System.out.println(st[top]);
        return st[top];
    }

    public void pop(){
        if(top==-1){
            System.out.println("stack underflow");
            return;
        }
        top=top-1;
    }
    public int size(){
        return top+1;
    }
    
    public static void main(String args[]){
        s0 s =new s0();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println(s.peek());
        s.pop();
        System.out.println(s.peek());
        System.out.println(s.size());
    }
}
