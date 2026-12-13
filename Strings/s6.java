package Strings;
import java.util.*;

//imp and most repetative question
//String compression 
public class s6 {
    public static String compress(String str){
        String newStr="";

        for(int i=0;i<str.length();i++){
        Integer count=1;
        while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
          count++;
          i++;
        }
        newStr += str.charAt(i);
        if(count >1){
            newStr +=count.toString();
        }
        }
        return newStr;
    }
    public static int vowel(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
                    char ch=str.charAt(i);

            if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
              count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        String str =sc.nextLine();
        System.out.println(compress(str));
         System.out.println(vowel(str));
    }
}
