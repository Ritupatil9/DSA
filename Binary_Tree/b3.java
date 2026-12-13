package Binary_Tree;
//DIAMETER OF TREE= no of nodes in longest path between 2 leaves
//can be pass through root or can be exist in subtree
//time complexity = O(n^2)
//for through root = lh+rh+1
//through subtree = left dia ,r diameter 
//max of these three will be diameter of the tree


public class b3 {
    static class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
 }
  public static int height(Node root){
    if(root==null){
        return 0;
    }
    int lh=height(root.left);
    int rh=height(root.right);
      return Math.max(lh,rh)+1;
  }
//height : O(n) time
//so for each node height : O(n^2)
  public static int diameter1(Node root){
    if(root==null){
        return 0;
    }
    int ld=diameter1(root.left);
    int rd=diameter1(root.right);
    int lh=height(root.left);
    int rh=height(root.right);
    //considing root condition

    int selfDiam =lh+rh+1;
    return Math.max(selfDiam,Math.max(rd, ld));
  }
 
   static class info{
    int diameter;
    int height;
    public info(int diameter,int height){
        this.diameter=diameter;
        this.height=height;
    }
   }
  //THIS IS IN O(n) TIME COMPLEXITY
  public static info diameter(Node root){
    if (root ==null){
        return new info(0,0);
    }
   
    info leftinfo =diameter(root.left);
   info rightinfo=diameter(root.right);
 
   int diameter =Math.max(Math.max(leftinfo.diameter ,rightinfo.diameter) ,leftinfo.height+rightinfo.height+1);
   int height =Math.max(leftinfo.height,rightinfo.height)+1;
   return new info(diameter,height);
  }
     public static void main(String args[]){
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.right = new Node(6);
     System.out.println(diameter(root).diameter);
    }
}
