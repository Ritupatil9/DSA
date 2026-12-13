package Hashing;
import java.util.*;
 
//Largets subarray with sum 0
public class h8 {
  public static void main(String args[]){
    int arr[]={5,2,4};
    HashMap<Integer ,Integer> map =new HashMap<>();
    //(sum ,index)
    int sum =0;
    int len =0;


    for(int j=0;j<arr.length ;j++){
        sum +=arr[j];
        if(map.containsKey(sum)){
            len=Math.max(len,j-map.get(sum));
        }else{
            map.put(sum,j);
        }
    }
       System.out.println(len);
  }  
}
