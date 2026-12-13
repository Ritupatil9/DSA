//UNDIRECTED :DFS , BFS , DSU(DISJOINT SET UNION)
//DIRECTED   :DFS , BFS , TOPOLOGICAL SORT

//==== UNDIRECTED GRAPH ========
//on curr node there can be 3 cases
//case 1 : vis[neigh] =true but not parent node    HAS CYCLE
//case 2 : vis[neigh] =true ans it is also parent   CANNOT DETERMINE SO CONTINUE
//case 3 : vis[neigh] =false  then perform DFS call(visit)

//REMEMBER :: visited && neighbour != parent
import java.util.*;

public class G5 {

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

        graph[1].add(new Edge(1,0,1));
        graph[1].add(new Edge(1,3,1));

        graph[2].add(new Edge(2,0,1));
        graph[2].add(new Edge(2,4,1));
        
       // graph[3].add(new Edge(3,4,1));
        graph[3].add(new Edge(3,1,1));
       // graph[3].add(new Edge(3,5,1));

        //graph[4].add(new Edge(4,5,1));
       // graph[4].add(new Edge(4,3,1));
        graph[4].add(new Edge(4,2,1));

       // graph[5].add(new Edge(5,4,1));
       // graph[5].add(new Edge(5,3,1));
       // graph[5].add(new Edge(5,6,1));

       // graph[6].add(new Edge(6,5,1));

     }
       static class Pair{
        int node;
        int parent ;
        public Pair(int node,int parent){
            this.node =node;
            this.parent = parent;
        }
     }
    //using bfs 
    public static boolean bfsCycle(ArrayList<Edge> graph[]){
        Queue<Pair> q =new LinkedList<>();
        boolean vis[] =new boolean[graph.length];

        q.add(new Pair(0,-1));
        vis[0] =true;
        while(!q.isEmpty()){
            Pair curr =q.remove();
            vis[curr.node] =true;

            for(int i=0;i<graph[curr.node].size();i++){
                Edge e =graph[curr.node].get(i);

                if(!vis[e.dest]){
                    vis[e.dest]=true;
                     q.add(new Pair(e.dest ,curr.node));

                }
                else if(e.dest!=curr.parent){
                    return true;
                }
            }
        }
                return false;
    }

    //using dfs is mostly used
    public static boolean isCycle(ArrayList<Edge> graph[]  ,int curr ,int parent ,boolean vis[]){
        if(!vis[curr]){
            vis[curr] =true;
             for(int i =0 ;i<graph[curr].size();i++){
                Edge e = graph[curr].get(i);

                if(!vis[e.dest]){
                   if( isCycle(graph, e.dest,curr, vis)){
                    return true;
                   }

                }else if(e.dest != parent){
                    return true;
                }
             }
            
             
        }
        return false;
    }
    public static void main(String args[]){
        int v=7;
        ArrayList<Edge> graph[] =new ArrayList[v];
        createGraph(graph);
        //System.out.println(isCycle(graph, 0, -1, new boolean[v]));
        System.out.println(bfsCycle(graph));
    }
}
