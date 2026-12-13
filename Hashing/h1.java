package Hashing;
import java.util.*;

public class h1 {
    public static void main(String[] args) {
        
        HashMap<String ,Integer> map =new HashMap<>();
       //Insert -O(1)
        map.put("India",100);
        map.put("China",150);
        map.put("US",50);

        System.out.println(map);
       //Geet -O(1)
       int population =map.get("India");
       System.out.println(population);

       //containsKey
       System.out.println(map.containsKey("India"));

       //remove -O(1)
       System.out.println(map.remove("China"));
       System.out.println(map);
     
       //Size
       System.out.println(map.size());

       //IS Empty
       map.clear();
       System.out.println(map.isEmpty());


    }
}
