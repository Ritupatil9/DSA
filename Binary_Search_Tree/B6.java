
import java.util.ArrayList;

//Merge 2 BST
//1--> BST1 inorder traversal
//2--> BST2 inorder  
//3--> merge both arrays and then create balanced tree


public class B6 {
    static class Node{
        int data;
        Node right,left;
        Node(int data){
            this.data=data;
            this.right=null;
            this.left=null;
        }
    }

    public static void inorder(Node root,ArrayList<Integer> arr){
        if(root==null){
            return;
        }

        inorder(root.left,arr);
        arr.add(root.data);
        inorder(root.right,arr);
    }
public static Node CreateBST(ArrayList<Integer> res ,int st,int end){
        if(st >end){
            return null;
        }
        int mid =(st+end)/2;
        Node root =new Node(res.get(mid));
        root.left =CreateBST(res, st, mid-1);
        root.right =CreateBST(res, mid+1, end);

        return root;
    }
    public static Node mergeBST(Node root1,Node root2){
        ArrayList<Integer> arr1 =new ArrayList<>();
        inorder(root1,arr1);

        ArrayList<Integer> arr2 =new ArrayList<>();
        inorder(root2,arr2);

        //merge
        int i=0,j=0;
        ArrayList<Integer> res =new ArrayList<>();
        while(i<arr1.size() &&j<arr2.size()){
            if(arr1.get(i) <= arr2.get(i)){
                res.add(arr1.get(i));
                i++;
            }
            else{
                res.add(arr2.get(j));
                j++;
            }
        }

        while(i<arr1.size()){
            res.add(arr1.get(i));
            i++;
        }
        while(j<arr2.size()){
            res.add(arr2.get(j));
            j++;
        }
        //sorted arraylist to balanced tree
         return CreateBST(res, 0, res.size()-1);

    }
    public static void preorder(Node root) {
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String args[]){
 
    Node root1 =new Node(2);
    root1.left = new Node(1);
    root1.right =new Node(4);

    Node root2 = new Node(9);
    root2.left =new Node(3);
    root2.right =new Node(12);

    Node root =mergeBST(root1, root2);
    preorder(root);
    }
}
