import java.util.*;

public class G8{

    public static class Edge{
        int src;
        int dest;
        public Edge(int src,int dest){
            this.dest =dest ;
            this.src =src ;
        }
    } 

    public static void createGraph(ArrayList<Edge> graph[]){
         for (int i = 0; i < graph.length; i++) {
             graph[i]=new ArrayList<>();
         }

        
        graph[2].add(new Edge(2, 3));
    
        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }


// TOPOLOGICAL SORT:used for DAG(Directed Acyclic Graph)
// linear order of vertices ie. every edge u--> v ,vertex u comes before v in the order

//using DFS: add stack
//stack :tracks what comes first 

public static void topSort(ArrayList<Edge> graph []){
    boolean vis[] =new boolean[graph.length];
    Stack<Integer> s =new Stack<>();

    for(int i=0;i<graph.length;i++){
        if(!vis[i]){
            topSortutil(graph,i,vis,s);
        }
    }
     while(!s.isEmpty()){
        System.out.print(s.pop()+" ");
     }
}

  public static void topSortutil(ArrayList<Edge> graph[],int curr,boolean[] vis,Stack<Integer> s){
    vis[curr] =true;
    for(int i=0;i<graph[curr].size();i++){
        Edge e =graph[curr].get(i);

        if(!vis[e.dest]){
            topSortutil(graph,e.dest,vis,s);
        }
    }
    s.push(curr);
  }
public static void main(String [] args){
  int v=6;
  ArrayList<Edge> graph[] =new ArrayList[v];
  createGraph(graph);
  topSort(graph);
}
}