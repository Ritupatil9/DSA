
import java.util.ArrayList;

//Root to leaf paths
//1-->Add node to path
//2-->travel to left subtree if leaf found print path
//backtrack to parent travel to right subtree if leaf found print path
//3--> travese to right subtree in same way

public class B2 {
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    } 
    public static void print(ArrayList<Integer> Path){
        for(int i=0;i<Path.size();i++){
            System.out.print(Path.get(i)+"--> ");
        }
        System.out.print("Null");
        System.out.println();
    }
    public static void printpath(Node root,ArrayList<Integer> Path){
        if(root ==null){
            return;
        }
        Path.add(root.data);

        if(root.left ==null && root.right ==null){
            print( Path);
        }
        printpath(root.left, Path);
        printpath(root.right, Path);

        Path.remove(Path.size()-1);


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
   public static void main(String args[]){
    int val[]={8,5,3,1,4,6,10,11,14};
    Node root =null;
    for(int i=0;i<val.length;i++){
            root =Buildtree(root, val[i]);
        }
    inorder(root);
    System.out.println("");
    printpath(root, new ArrayList<>());
    
   } 
}
