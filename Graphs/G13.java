import java.util.*;
public class G13 {

    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int src,int dest,int wt){
            this.dest=dest;
            this.src=src;
            this.wt=wt;
        }
    }
    static class Pair implements Comparable<Pair>{
        int n;
        int cost;
        public Pair(int n ,int cost){
            this.n =n ;
            this.cost =cost ;
        }
        @Override
        public int compareTo(Pair p2){
            return this.cost -p2.cost;
        }
    }
    public static void prims(ArrayList<Edge> graph[]){
        boolean vis[] =new boolean[graph.length];
        PriorityQueue<Pair> pq =new PriorityQueue<>();

        pq.add(new Pair(0,0));
        int finalCost =0;
        while(!pq.isEmpty()){
            Pair curr=pq.remove();
            if(!vis[curr.n]){
                vis[curr.n] =true;
                finalCost+=curr.cost;

                for(int i=0;i<graph[curr.n].size();i++){
                    Edge e=graph[curr.n].get(i);
                    pq.add(new Pair(e.dest,e.wt));
                }
            }
        }
        System.out.println("Final cost of MST: " + finalCost);
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
       
        graph[0].add(new Edge(0,1,10));
        graph[0].add(new Edge(0,2,15));
        graph[0].add(new Edge(0,3,30));


        graph[1].add(new Edge(1,0,10));
        graph[1].add(new Edge(1,3,40));

        graph[2].add(new Edge(2,0,15));
        graph[2].add(new Edge(2,3,50));
        
        graph[3].add(new Edge(3,1,40));
        graph[3].add(new Edge(3,2,50));

    }
    public static void main(String args[]){
        int v= 6;
      ArrayList<Edge> graph[] =new ArrayList[v];
      createGraph(graph);
      prims(graph);
    }
}
