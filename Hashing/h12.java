package Hashing;
import java.util.*;

//chapter 2 :Hashing(Lookup Pattern)
//uses 2 data structure :HashSet and HashMap 
public class h12 {

    //TWO SUM PROBLEM 
    //arr[i]+x=target
    public static int[]  twosum(int arr[],int target) {
        HashMap<Integer,Integer> map =new HashMap<>();
       for(int i=0;i<arr.length ;i++){
        int complement =target -arr[i];

        if(map.containsKey(complement)){
            return new int[]{map.get(complement),i};
        }
        map.put(arr[i],i);
       }
    return new int[]{-1,-1};
    } 
    //INTERSECTION OF TWO ARRAYS
    public static void intersection(int arr1[],int arr2[]){
        HashSet<Integer > set =new HashSet<>();
        HashSet<Integer> intersection =new HashSet<>();

        for(int i=0;i<arr1.length ;i++){
            set.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            if(set.contains(arr2[i])){
                intersection.add(arr2[i]);
                set.remove(arr2[i]);
            }
        }
        System.out.println(intersection);

    }    
    //LONGEST CONSECUTIVE SEQUENCE

    public static void longestsequence(int arr[]){
        HashSet<Integer> set =new HashSet<>();
        for(int i=0;i<arr.length ;i++){
            set.add(arr[i]);
        }
        int longestStreak =0;
        for(int i=0;i<arr.length ;i++){ 
            if(!set.contains(arr[i]-1)){
                int curr =arr[i];
                int Streak =1;

                while(set.contains(curr+1)){
                    curr +=1;
                    Streak +=1;
                }
                longestStreak =Math.max(longestStreak,Streak);
            }
        }
        System.out.println(longestStreak);
    }
    public static void main(String args[]){
      int arr1[]={12,3,4,3,2};
      int arr2[]={12,3,0,9,8};
      int target =7;
      //int result[]=twosum(arr,target);

      //System.out.println(result[0]+", "+result[1] );
      intersection(arr1,arr2);
      longestsequence(arr1);

    }
}
