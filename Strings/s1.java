package Strings;
import java.util.*;
public class s1 {

    public static void printletter(String str){
        for(int i=0; i<str.length();i++){
          System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        String str="Ritu";
        String str1=new String("abcd");
        //Strings are immutable(cant update)

    Scanner sc=new Scanner(System.in);
      //String name=sc.next();//only word
        String name=sc.nextLine();//whole line
        System.out.println(name);

       String fullname="Ritu Patil";
       //use length function to find length
       System.out.println(fullname.length());

       //concatination of strings
       String firstname="Ritu";
       String lastname="Patil";
       String fullName=firstname+" "+lastname;
       System.out.println(fullName);

       //to find letter from indexes
       System.out.println(fullname.charAt(1));
    printletter(str);
    } 
}
