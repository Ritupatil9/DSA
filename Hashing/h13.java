package Hashing;
import java.util.HashMap;
//Chapter 3
public class h13 {
    //VALID ANAGRAM
    public static void anagram(String s,String t){
        if(s.length() !=t.length()){
            System.out.println("Not an anagram");
            return;
        }
        HashMap<Character ,Integer> map =new HashMap<>();
        for(int i=0;i<s.length() ;i++){
            char ch =s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1 );
        }
        for(int i=0;i<t.length();i++){
            char ch =t.charAt(i);
            if(!map.containsKey(ch)){
                System.out.println("Not an anagram");
                return;
            }
            if(map.get(ch)==1){
                map.remove(ch);
            }else{
                map.put(ch,map.get(ch)-1);
            }
        }   
        System.out.println("An anagram");
    }
    //FIRST UNIQUE CHARACTER
    public static void  firstchar(String s){
        HashMap<Character ,Integer> map =new HashMap<>();
        for(int i=0;i<s.length() ;i++){
            char ch =s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1 );
        }
        for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
            if(map.get(ch)==1){
                System.out.println("First unique character is "+ch);
                return;
            }
        }
        System.out.println("No unique character");
    }
    //ISOMORPHIC STRINGS
    public static boolean isIsomorphic(String s,String t){
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 2: first string ki frequency count karo
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 3: second string ke characters minus karo
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);

            // agar char map me nahi hai -> not anagram
            if (!map.containsKey(ch)) {
                return false;
            }

            // count reduce karo
            map.put(ch, map.get(ch) - 1);

            // agar count 0 ho gaya toh remove kar do
            if (map.get(ch) == 0) {
                map.remove(ch);
            }
        }

        // Step 4: agar map empty hai -> anagram
        return map.isEmpty();
    }
    //GROUP ANAGRAMS
    
    public static void main(String args[]){
     String s ="race";
     String t ="care";
     //anagram(s,t);
     System.out.println(isIsomorphic(s, t));
    }
}
