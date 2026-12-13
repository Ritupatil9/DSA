
import java.util.ArrayList;

//Sorted Array to Balanced BST
//BST inorder is sorted sequence

public class B5 {
    static class Node{
        int data;
        Node right,left;
        Node(int data){
            this.data=data;
            this.right=null;
            this.left=null;
        }
    }

    public static Node Balancedtree(int val[],int st,int end){
   //middle will be root of tree
   //left ele will be in left subtree lese in right
      if(st >end){
        return null;
      }
     int mid =(st+end)/2;
     Node root = new Node(val[mid]);

     root.left =Balancedtree(val, st, mid-1);
     root.right =Balancedtree(val, mid+1, end);
     
     return root;

    }

    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);

    }

    public static void inorder(Node root,ArrayList<Integer> inorder){
        if(root==null){
            return ;
        }
        inorder(root.left,inorder);
        inorder.add(root.data);
        inorder(root.right,inorder);
    }

    public static Node CreateBST(ArrayList<Integer> inorder ,int st,int end){
        if(st >end){
            return null;
        }
        int mid =(st+end)/2;
        Node root =new Node(inorder.get(mid));
        root.left =CreateBST(inorder, st, mid-1);
        root.right =CreateBST(inorder, mid+1, end);

        return root;
    }
    //Convert BST to Balanced BST
     public static Node BalancedBST(Node root){
        //inorder seq
        ArrayList<Integer> inorder =new ArrayList<>();
        inorder(root,inorder);
        //sorted inorder ==>>balaced tree
        root =CreateBST(inorder, 0,inorder.size()-1 );
        return root;
     }

    public static void main(String args[]){
       //int val[]={3,5,6,8,10,11,12};
       //Node root =Balancedtree(val, 0, val.length-1);
       //preorder(root);

       Node root =new Node(8);
       root.left =new Node(6);
       root.left.left =new Node(5);
       root.left.left.left =new Node(3);

       root.right =new Node(10);
       root.right.right =new Node(11);
       root.right.right.right =new Node(12);
 
      root =  BalancedBST(root);
      preorder(root);
    }
}
