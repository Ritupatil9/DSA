package Heaps;
//Connect N ropes

import java.util.PriorityQueue;

public class h4 {
    public static void main(String[] args) {
        int ropes[]={2,3,3,4,6} ;

        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<ropes.length;i++){
            pq.add(ropes[i]);
        }
         int cost =0;
         while(pq.size()>1){
            int min =pq.remove();
            int secmin =pq.remove();
            cost+=min+secmin;
            pq.add(min+secmin);
         } 
         System.out.println("cost = "+cost);
       }
}
