package Binary_Tree;
//Min difference between 2 nodes is the edges between those those 2 nodes

public class b7{
    static class Node{
     int data;
     Node right,left;
      Node(int data){
        this.data=data;
        this.right=null;
        this.left=null;
     }
    }
    public static Node LCA(Node root,int n1,int n2){
    if(root ==null ||root.data ==n1 ||root.data==n2){
        return root;
    }
    Node leftfound=LCA(root.left, n1, n2);
    Node rightfound=LCA(root.right, n1, n2);
     if(leftfound==null){
        return rightfound;
     }
     if(rightfound==null){
        return leftfound;
     }
     return root;
    }
    public static int lcaDist(Node root,int n){
        if(root==null){
            return -1;
        }
        if(root.data==n){
            return 0;
        }
        int leftdist =lcaDist(root.left, n);
        int rightdist =lcaDist(root.right, n);
        if(leftdist==-2&&rightdist==-1){
            return -1;
        }
        else if(leftdist==-1){
            return rightdist+1;

        }else{
            return leftdist+1;
        }
    }
    public static int mindis(Node root,int n1,int n2){
        Node lca=LCA(root, n1, n2);
        return lcaDist(lca,n1)+lcaDist(lca,n2);

    }
  public static void main (String args[]){
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7);
    System.out.println(mindis(root, 4, 5));
  }
}