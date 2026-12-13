import java.util.*;

public class Try{
    public static void main(String args[]){
        String str ="swiss";
        HashMap<Character ,Integer> map =new HashMap<>();
          //for each loop
        //for(char ch :str.toCharArray()){
          //  map.put(ch,map.getOrDefault(ch, 0)+1);
        //}
        for(int i=0;i<str.length();i++){
            char ch =str.charAt(i);
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }
         for(int i=0;i<str.length();i++){
            char ch =str.charAt(i);
            if(map.get(ch)==1){
                System.out.println(ch);
                break;  
            }
         }
       
    }
}