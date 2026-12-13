package Binary_Tree;

import java.util.LinkedList;
import java.util.Queue;

//Preorder Traversal =Root-leftsubtree-right subtree 
//Postorder Traversal =leftsubtree-right subtree-root
//Inorder Traversal =leftsubtree-root-right subtree
public class b1{

    static class    Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data =data;
            this.left=null;
            this.right=null;
        }
    }


    static class BinaryTree{
        static int ind = -1;

        public static Node buildTree(int nodes[]){
            ind++;
            if(nodes[ind]==-1){
                return null;
            }
            Node newNode =new Node(nodes[ind]);
            newNode.left =buildTree(nodes);
            newNode.right =buildTree(nodes);
            return newNode;
        }
    }

    public static void preorder(Node root){//O(n) time complexity  
        if(root==null){
            
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);   
    }

    public static void Ineorder(Node root){//O(n) time complexity  
        if(root==null){
            return;
        }
        
        Ineorder(root.left);
        System.out.print(root.data+" ");
        Ineorder(root.right);   
    }

    public static void Postorder(Node root){//O(n) time complexity  
        if(root==null){
            return;
        }
        Postorder(root.left);
        Postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void levelTraversal(Node root){
        Queue<Node> q =new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node curr=q.poll();
            System.out.print(curr.data+" ");
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }

        }

    }
    public static void main(String args[]){
    int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
    BinaryTree tree = new BinaryTree();
    Node root = tree.buildTree(nodes);  
    System.out.println(root.data);
    System.out.print("Preorder traversal: ");
    preorder(root);
    System.out.println();
    System.out.print("Inorder traversal: ");
    Ineorder(root);
    System.out.println();
    System.out.print("Postorder traversal: ");
    Postorder(root);
    System.out.println();
    System.out.print("Level-order traversal: ");
    levelTraversal(root);
    System.out.println();
    }
}