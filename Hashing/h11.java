package Hashing;

import java.util.HashMap;

public class h11 {
    //frequency of array elements
    public static void frequency(int arr[]){
        HashMap<Integer,Integer> map =new HashMap<>();
        //<element, index>

        for(int i=0;i<arr.length ;i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        System.out.println(map);
    }
    //FREQ=UNCY OF LETTERS IN WORD
    public static void frequency2(String s){
         HashMap<Character,Integer> hm =new HashMap<>();
         for(char ch: s.toCharArray()){
            hm.put(ch, hm.getOrDefault(ch, 0)+1);
         }
         System.out.println(hm);
    }

    //RETURN COUNT OF DUPLICATES
    public static void duplicates(int arr[]){
        HashMap<Integer,Integer> map =new HashMap<>();
        //<element, index>

        for(int i=0;i<arr.length ;i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        int count =0 ;
         for(int i:map.keySet()){
            if(map.get(i) >1){
               count++;   
            }
         }
         System.out.println(count);
    }
    //FIND FIRST NON REPEATINING LETTER
    public static void firstnonrepeating(String s){
         HashMap<Character ,Integer> map =new HashMap<>();
         for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
             map.put(ch,map.getOrDefault(ch, 0)+1);
         }
         //first non repeting
         for(int i=0;i<s.length();i++){
                if(map.get(s.charAt(i)) == 1){
                    System.out.println(s.charAt(i));
                    return;
                }
         }
         System.out.println(-1);
    }

    //MAJORUTY ELEMENT
    public static void majority(int arr[]){
        HashMap<Integer,Integer> map =new HashMap<>();
        //<element, index>

        for(int i=0;i<arr.length ;i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        int max=0;
        int ans =0;
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])>max){
                max=map.get(arr[i]);//count
                ans=arr[i];//element which is majority
            }
        }
        System.out.println(ans);
    }

    public static void main(String args[]){
        int arr[] ={1,1,2,2,2};
        String s="rirint";
       // frequency(arr);
       //  frequency2(s);
       // duplicates(arr);
       //firstnonrepeating(s);
       majority(arr);
    }
}
