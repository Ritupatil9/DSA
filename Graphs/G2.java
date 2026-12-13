import java.util.*;

public class G2{
    //BFS

    // Edges =(src,dest,weight)
     static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s,int d,int w){
            this.src=s;
            this.dest=d;
            this.wt=w;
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

    public static void bfs(ArrayList<Edge> graph[]){
      //queue implement
      Queue<Integer> q = new LinkedList<>();
      boolean vis[]    = new boolean[graph.length] ;
       
      q.add(0);
    //jab tak queue empty hai 
    while(!q.isEmpty()){
      int curr =q.remove();
      if(!vis[curr]){
        System.out.print(curr+ " ");
        vis[curr] = true ;
        // curr ke neighnours ko add kar queue mai
        for(int i=0 ; i<graph[curr].size() ;i++){
            Edge e =graph[curr].get(i);
            q.add(e.dest);
        }
      }
    }
    }

    public static void dfs(ArrayList<Edge> graph[],int curr ,boolean vis[]){
        //USES Recursion
        if(!vis[curr]){
            System.out.print(curr+" ");
            vis[curr] =true;

            for(int i=0;i<graph[curr].size();i++){
                Edge e =graph[curr].get(i);
                if(!vis[e.dest]){
                    dfs(graph,e.dest,vis);
                }
            }
        }
    }
   
    public static void main(String args[]){
        int v=7;
        ArrayList<Edge>[] graph =new ArrayList[v];//null--empty arraylist
       createGraph(graph);
     //2 neightbours
     for(int i=0;i<graph[2].size();i++){
        Edge e =graph[2].get(i);
        //System.out.print(e.dest+" ");
     }
        bfs(graph);
        System.out.println("");
        dfs(graph,0,new boolean[v]);
         
    }
}