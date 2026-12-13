//Print in Range
//k1<=root and k2<=root SO LS AND RS
//root>k2   :call RS
//root<k1 : call LS
public class B1 {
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
   public static void printRange(Node root,int k1,int k2){
         //case 1:k1<=root and k2<=root SO LS AND RS
            if(root==null){
                return;
            }
        if(root.data>=k1 && root.data<=k2){
            printRange(root.left, k1, k2);
            System.out.print(root.data+" ");
            printRange(root.right, k1, k2);
        }

        //case2:root<k1   :call LS
        else if(root.data>k1){
        printRange(root.left, k1, k2);
        }
        else{
            printRange(root.right, k1, k2);
        }
    }
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }  
   public static void main(String args[]){
    int val[]={5,2,3,7,6,4};
    Node root =null;
    for(int i=0;i<val.length;i++){
            root =Buildtree(root, val[i]);
        }
    inorder(root);
    System.out.println("");
    printRange(root, 4, 6);
   } 
}
