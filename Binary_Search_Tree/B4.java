public class B4 {
    static class Node{
       int data;
       Node right,left;
       Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
       }
    }
    public static Node Mirror(Node root){
        if (root ==null){
            return null;
        }
        //left subtree mirror
        Node leftSub = Mirror(root.left);
        //right subtree mirror
        Node rightSub =Mirror(root.right);

        root.left=rightSub;
        root.right =leftSub;
        return root;
    }
    
    public static void inorder(Node root){
        if(root ==null){
            return;
        }
        
        System.out.print(root.data+" ");
        inorder(root.left);
        inorder(root.right);
    }
    public static void main(String args[]){
        Node root = new Node(8);
    root.left = new Node(5);
    root.right = new Node(10);
    root.left.left = new Node(3);
    root.left.right = new Node(6);
    root.right.right = new Node(11);

    //root = Mirror(root);
    inorder(Mirror(root));
    }
}
