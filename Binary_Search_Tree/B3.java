//Valide BST

public class B3 {
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    } 

    public static Node Buildtree(Node root,int val){
            if(root==null){
                root =new Node(val);
                return root;
            }
            if(root.data>val){
              root.left =  Buildtree(root.left,val);
            }else{
                root.right =Buildtree(root.right,val);
            }
            return root;
    }
   
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }  

    //Approach 1 
    //if inorder traversal  is sorted then it is VALID
    
    //Approach 2
    //check if max value of left subtree(INORDER PREDECESSOR) < Root
    //and min value in right subtree(INORDER SUCESSOR) > Root

    public static boolean isValid(Node root,Node min,Node max){
        
        if(root == null){
            return true;
        }
        //right tree
        if(min!=null && root.data<=min.data){
            return false;
        }
        else if (max!=null && root.data>=max.data) {
            return false;
        }
        return isValid(root.left,min,root) && isValid(root.right,root,max);
    }
   public static void main(String args[]){
    int val[]={5,2,3,7,6,4};
    Node root =null;
    for(int i=0;i<val.length;i++){
            root =Buildtree(root, val[i]);
        }
    inorder(root);
    System.out.println("");
    
    System.out.println(isValid(root, null, null));
   } 
}
