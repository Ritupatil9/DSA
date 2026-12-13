//TopView Of tree
package Binary_Tree;

import java.util.*;
//top View of tree
//Hash Map - stores key(unique)-value pairs
// HashMap<String,Integer> map =new HashMap<>();
//add and remove time complexity is O(1).
//level order traversal
public class b5 {
    static class Node{
        int data;
        Node left,right;
        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class info{
        Node node;
        int hd;//horizontal distance
        public info(Node node,int hd){
            this.node=node;
            this.hd=hd;

        }
    }
    public static void TopView(Node root){
        //Queue for level wise transversal
        Queue<info> q=new LinkedList<>();
        HashMap<Integer,Node> map =new HashMap<>();

        int min=0 ,max=0;
        q.add(new info( root,0));
        //q.add(null);

        while(!q.isEmpty()){
            info curr=q.remove();
                        
            // first node at this horizontal distance
            if(!map.containsKey(curr.hd)){
                map.put(curr.hd,curr.node);
            }
            //Left child
            if(curr.node.left!=null){
                q.add(new info(curr.node.left,curr.hd-1));
                min =Math.min(min,curr.hd-1);
            }
            //right child
            if(curr.node.right!=null){
                q.add(new info(curr.node.right,curr.hd+1));
                max =Math.max(max,curr.hd+1);
            }
        }
            for(int i=min;i<=max;i++){
                System.out.print(map.get(i).data+" ");
            }
            System.out.println(); 

    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);    
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        TopView(root);
    }     
}