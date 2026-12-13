public class t2 {
    static class Node {
    Node[] children =new Node[26];
    boolean eow = false;
    int freq ;
    public Node(){
        for(int i=0;i<children.length;i++){
            children[i] = null;
        }
        freq=1;
    }
        
    }

    public static Node root =new Node();

    public static void insert(String word){
        Node curr =root;
    for(int i=0;i<word.length();i++){
        int idx =word.charAt(i) -'a';
        if(curr.children[idx] == null){
            curr.children[idx] =new Node();
        }else{
            curr.children[idx].freq++;
        }
        curr=curr.children[idx];
    }
        curr.eow =true ;
 }
 
    public static void findprefix(Node root,String ans,int []idx){
       for(int i=0;i<26;i++){
        
       }
    }
    public static void main(String args[]){
        String arr[] ={ "zebra" ,"dog" , "duck" ,"dove"};
        for(int i=0;i<arr.length;i++){
            insert(arr[i]);
        }
        root.freq =-1;
        findprefix();
    }
}
