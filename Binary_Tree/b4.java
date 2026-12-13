package Binary_Tree;
//Subtree of another tree
//True if subtree exist in same structure /format
//1.find subroot in tree
//2.check identical  = for that it is eary to check non identical
//node.data not match with subroot.data
//node  is null and subroot is null
//left or right subtree of both tree are notidentical
public class b4 {
    static class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }

    public static boolean isIdentical(Node node,Node subroot){
        //base case
        if(node==null && subroot==null){
            return true;
        }
        //if one of them is null and other is not null
        else if(node==null || subroot==null||node.data!=subroot.data){
            return false;
        }
        //check for left and right subtree
        return isIdentical(node.left,subroot.left) && isIdentical(node.right,subroot.right);
    }

    public static boolean isSubtree(Node root ,Node subroot){
        if(root==null){
            return false;
        }else if(root.data==subroot.data){
            if(isIdentical(root,subroot)){
                return true;
            }
        }
        //int leftsubtree =isSubtree(root.left ,subroot);
        //int rightsubtree =isSubtree(root.right ,subroot);
        //if one is false then also return false
        return isSubtree(root.left,subroot) || isSubtree(root.right,subroot);
      
    }
    public static void main(String args[]){
    Node root = new Node(1);
    root.left = new Node(2);    
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7);
    //subtree
    //Node subroot = new Node(2);
    Node subroot = new Node(2);
    subroot.left = new Node(4);
    subroot.right = new Node(5);
    System.out.println(isSubtree(root,subroot));
    }
}
}