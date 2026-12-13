import java.util.*;

//======DIRECTED GRAPH CYCLE DETECTION USING BFS========
//recStack[neighbour] == true
//visited[] + recStack[] dono chahiye

public class G6 {

    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s,int d,int w){
            this.src =s;
            this.dest =d;
            this.wt =w;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length ;i++){
            graph[i] =new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,1));
        graph[0].add(new Edge(0,2,1));

        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,1));

        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,4,1));
        
        graph[3].add(new Edge(3,4,1));
        graph[3].add(new Edge(3,1,1));
        graph[3].add(new Edge(3,5,1));

        graph[4].add(new Edge(4,5,1));
        graph[4].add(new Edge(4,3,1));
        graph[4].add(new Edge(4,2,1));

        graph[5].add(new Edge(5,4,1));
        graph[5].add(new Edge(5,3,1));
        graph[5].add(new Edge(5,6,1));

        graph[6].add(new Edge(6,5,1));

     }  
    // Using DFS
     public static boolean isCycle(ArrayList<Edge> graph[] ,int curr,boolean vis[],boolean recStack[]){
        //boolean vis[] =new boolean[graph.length];
        vis[curr] =true;
        recStack[curr] =true;
         
        for(int i=0;i<graph[curr].size();i++){
            Edge e =graph[curr].get(i);
            if(recStack[e.dest]){
                return true;
            }
           
            if(!vis[e.dest]){
                if(isCycle(graph,e.dest,vis,recStack)){
                    return true;
                }
            }
        }
        recStack[curr] =false;
        return false;
     }
    public static void main(String args[]){
        int v=7;
        ArrayList<Edge> graph[] =new ArrayList[v];
        createGraph(graph);
        System.out.println(isCycle(graph,0,new boolean[v],new boolean[v]));
    }
}
