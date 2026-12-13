package Heaps;
//Heap is binary tree type data structure 
//Implementation using array/ArrayList

import java.util.ArrayList;


//COMPLETE BT: All levels are completely filled except last one ,
// which is also filled from left to right

//Min Heap :Child >=Parent
//Max Heap :Child <=Parent

//Node idx    = i
//Left child  = 2i + 1
//Right child = 2i + 2
//Child=x then parent = (x-1)/2
public class h1 {

    static class heap{
    //Insertion in Heap
    //Add at last index then check for Min/Max heap condition
    //swap if condition voilets .
        ArrayList<Integer> arr =new ArrayList<>();

        public void add(int data ){//O(logn)
            //add at last index
            arr.add(data);
            int x =(arr.size()-1);
            int par =(x-1)/2;

                while(x>0 && arr.get(x)<arr.get(par)){//O(logn)
                    //swap
                    int temp =arr.get(x);
                    arr.set(x,arr.get(par));
                    arr.set(par,temp);
                    x = par;
                    par = (x-1)/2;
                }
        }
    

   //Peek in heap
   
   public int peek(){
    if(arr.size()==0) return -1; // or throw exception
    return arr.get(0);
   }

   //Delete in heap
   public int remove(){
    //swap first and last element
    int data =arr.get(0);
    int last =arr.size()-1;
    arr.set(0,arr.get(last));
    //remove the last element 
    arr.remove(last);
    //heapify

    int i=0;
    while(i<arr.size()){
        int left =2*i+1;
        int right=2*i+2;
        int minindx=i;

        if(left<arr.size() && arr.get(minindx)>arr.get(left)){
            minindx=left;
        }
        if(right<arr.size() && arr.get(minindx)>arr.get(right)){
            minindx=right;
        }
        if(minindx!=i){
           
            //swap
            int temp =arr.get(i);
            arr.set(i,arr.get(minindx));
            arr.set(minindx,temp);
            i=minindx;
        }
    }
        return data;
   }

       public boolean isEmpty(){
        return arr.size()==0;
       }
} 
    public static void main(String[] args) {
        heap h =new heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(2 );
        h.add(5);
        while(!h.isEmpty()){
            System.out.print(h.peek()+" ");
            h.remove();
        }

        h.remove();
    }
}
