package Binary_Tree;
//k th level of tree:print nodes at level k
//Level order -iterative method

import java.util.ArrayList;

//Approach Recursively=Preorder

public class b6 {
    static class Node{
        int data;
        Node right,left;
        Node(int data){
            this.data=data;
            this.right=null;
            this.left=null;
        }
    }
    public static void klevel(Node root ,int level ,int k){
    if(root==null){
        return ;
    }
    if(level==k){
        System.out.print(root.data+" ");
        return;
    }
    klevel(root.left, level+1, k);
    klevel(root.right, level+1, k);

    }

    //Lowest(first) Common ansectors:LCA
    //1-->root to node path
    //2--> last common node
    public static boolean getpath(Node root,int n ,ArrayList<Node> path){
      if(root ==null){
        return false;
      }
      path.add(root);
      if(root.data==n){
        return true;

      }
      boolean leftfound=getpath(root.left, n, path);
      boolean rightfound=getpath(root.right, n, path);

      if(leftfound ||rightfound){
        return true;
      }
      path.remove(path.size()-1);
      return false;
    }
    public static Node LCA(Node root,int n1,int n2){

        ArrayList<Node> path1=new ArrayList<>();
        ArrayList<Node> path2 =new ArrayList<>();
      
        getpath(root ,n1,path1);
        getpath(root,n2,path2);
         int i=0;

        for(i=0;i<path1.size()&& i< path2.size();i++){
               if(path1.get(i)!=path2.get(i)){
                break;
               }
        }

        //last equal node
        Node lca =path2.get(i-1);
        return lca;
    }

    //APPROACH 2
    //it will be thr first anscestor subtree in which n1 & n2 nodes exist

    public static Node LCA2(Node root ,int n1,int n2){
        if(root==null||root.data==n1 || root.data==n2){
            return root;
        }
        Node leftlca=LCA2(root.left, n1, n2);
        Node rightlca=LCA2(root.right, n1, n2);
        
        if(rightlca==null){
            return leftlca;
        }if(leftlca==null){
            return rightlca;
        }
        return root;
        

    }
    public static void main(String args[]){
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7); 
    int k =3;

    //klevel(root, 1, k);
    System.out.println( LCA2(root, 4,6).data);
    }
}
