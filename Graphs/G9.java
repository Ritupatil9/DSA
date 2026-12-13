
import java.util.*;

//TOPOLOGICAL SORT :BFS 
//use in-degree and out-degree
//DAG has atleast one vertex with in-degree 0 and one vertex with out-degree 0.

public class G9{
    static class Edge{
        int src;
        int dest;
        public Edge(int src,int dest){
            this.dest =dest ;
            this.src =src ;
        }
    }

    static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] =new ArrayList<>();
        }

        graph[2].add(new Edge(2, 3));
    
        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    
    public static void topSort(ArrayList<Edge> graph[]){
       int indeg[] =new int[graph.length];

       for (int i = 0; i < graph.length; i++) {
        for (Edge e : graph[i]) {
            indeg[e.dest]++;
        }
    }
       Queue<Integer> q =new LinkedList<>();
       //add nodes with degree 0
       for(int i=0;i< indeg.length ;i++){
          if(indeg[i] == 0){
            q.add(i);
          }
       }

       //bfs

       while(!q.isEmpty()){
        int curr =q.remove();
        System.out.print(curr +" ");

        for(int i=0;i<graph[curr].size();i++){
            Edge e =graph[curr].get(i);
            indeg[e.dest]--;
            if(indeg[e.dest] == 0){
                q.add(e.dest);
            }
        }
       }
       System.out.println();
    }
    public static void main(String[] args) {
        ArrayList<Edge> graph[] =new ArrayList[6];
        createGraph(graph);
        topSort(graph);
        
    }
}