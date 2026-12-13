package Queue;

import java.util.*;

//1 2 3 4 5 6 7 8 9 10
//output = 1 6 2 7 3 8 4 9 5 10
public class Q8 {
    public static void interleave(Queue<Integer> q){
     Queue<Integer> firsthalf =new LinkedList<>();
    int size =q.size();

    for(int i=0;i<size/2 ;i++){
        firsthalf.add(q.remove());
    }    
        while(!firsthalf.isEmpty()){
            q.add(firsthalf.remove());
            q.add(q.remove());

        
    }
 }
   public static void main(String args[]){
    //find the size of queue then size/2 element store in anather queue
    //interleave in original queue
    Queue<Integer> q= new LinkedList<>();
    q.add(1);
    q.add(3);
    q.add(2);
    q.add(4);
    q.add(5);
    q.add(6);
    q.add(7);
    q.add(8);
     
    interleave(q);
    
     while(!q.isEmpty()){
        System.out.print(q.remove()+" ");
     }
             System.out.println(" ");
   }
    
}
