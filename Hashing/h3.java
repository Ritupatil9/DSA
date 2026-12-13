//majority element
package Hashing;

//given an integer array of size n .find all ele taht appears more than n/3 times
import java.util.*;

public class h3{
    public static void main(String args[]){
        int arr[]={1,2,3,4,2,2,2,2};
        HashMap<Integer ,Integer> map =new HashMap<>();
        
        // if(map.containsKey(arr[i])){
        //   map.put(arr[i],map.get(arr[i])+1);
        //  }
        // else{
        //  map.put(arr[i] ,1);
        //  }

        
        for(int i=0;i<arr.length ;i++){
            map.put(arr[i],map.getOrDefault(arr[i], 0)+1);
        }
         
        Set<Integer> keySet =map.keySet();
        for(Integer key :keySet){
            if(map.get(key) >arr.length/3){
                System.out.println(key);
            }
        }
        System.out.println(map);
    }
}