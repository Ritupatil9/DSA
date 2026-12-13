//Time complexity :O(H) h=height of tree
//Left Subtree Nodes < Root
//Right Subtree Nodes > Root
//inorder gives a sortd sequence

//  Bulid a BST from given values
public class B0{
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
  
    public static Node insert(Node root,int val){
            if(root==null){
                root =new Node(val);
                return root;
            }
            if(root.data>val){
              root.left =  insert(root.left,val);
            }else{
                root.right =insert(root.right,val);
            }
            return root;
    }

    public static void inorder(Node root){
        if(root==null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    //Search in BST
    public static boolean Search(Node root,int val){
        //base case
        if(root==null){
            return false;
        }
      if(root.data==val){
         return true;
      }
      if(root.data>val){
        return Search(root.left,val);
      }
      else{
        return Search(root.right,val);
      }
    }

    //Delete a Node
//Cases = No child : Delete node and return Null to parent
   //One child :Replace the node with child node
   //Two child :Replace with inorder successor(next node in inorder) & 
   //Delete the node for inorder successor
  //Inorder successor =leftmost node in right subtree
   public static Node Delete(Node root ,int val){
         if(root.data < val){
            root.right =Delete(root.right ,val);
         }else if(root.data > val){
            root.left =Delete(root.left, val);
         }

         else{
         //case 1-leaf node
         if(root.right ==null && root.left ==null){
            return null;
         }

         //case 2- node with single child
         if(root.left == null){
            return root.right;
         }else if(root.right ==null){
            return root.left;
         }
        

         //case 3-node with both child
        Node IS =FindeInorderSuccessor(root.right);
        root.data=IS.data;
        root.right =Delete(root.right, IS.data);
         
         }
         return root;
   }

   public static Node FindeInorderSuccessor(Node root){
    while(root.left!=null){
        root=root.left;
    }
    return root;
   }

    public static void main(String args[]){
        int Values[]={5,1,3,4,2,7,6,8};
        Node root =null;

        for(int i=0;i<Values.length;i++){
            root =insert(root, Values[i]);
        }
        inorder(root);
        System.out.println();
        System.out.println(Search(root, 6));

        Delete(root, 5);
        inorder(root);
    }
}