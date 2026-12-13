package Queue;
import java.util.*;

public class Q14 {
   
      public static int mincost(int ropes[]){
       PriorityQueue<Integer> pq = new PriorityQueue<>();
       //add al ropes in queue
        for(int i=0; i<ropes.length ; i++){
            pq.add(ropes[i]);
        }
        int cost=0;
        while(pq.size()>1){
            int first =pq.poll();
            int sec =pq.poll();
             int sum=first +sec;
             cost +=sum;
             pq.add(sum);
        }

        return cost;
    }
       public static void main(String arg[]){
        int ropes[]={4,3,2,6};
        System.out.println(mincost(ropes));
       }
   }

