package Binary_Tree;
//Height of binary tree
//Count of nodes

public class b2 {
    static class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
 }
 //count no of nodes in tree
 public static int count(Node root){
    if(root==null){
        return 0;
    }
    int lcount =count(root.left);
    int rcount =count(root.right);
    
    return lcount+rcount+1;

 }
  public static int height(Node root){
    if(root==null){
        return 0; 
    }
    int leftHeight = height(root.left);
    int rightHeight = height(root.right);
    return Math.max(leftHeight, rightHeight) + 1;
  }

    //calculate the sum of nodes
  public static int sum(Node root){
     if(root==null){
        return 0;
     }
    int leftsum=sum(root.left);
    int rightsum=sum(root.right);
    return leftsum+rightsum+root.data;
  }
    public static void main(String args[]){
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.right = new Node(6);
    System.out.println(height(root));
    System.out.println(sum(root));
    }
}
