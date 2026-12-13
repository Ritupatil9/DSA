package Strings;
//Q1:check if string is palindrome or not
public class s2 {
    public static boolean isPalindrome(String str){
        int n=str.length();
        for(int i=0;i<n/2;i++){
            if(str.charAt(i)!=str.charAt(n-i-1)){
              return false;
            }
        }
        return true;
    }

    
    public static void main(String[] args) {
        String str = "noon";
       // isPalindrome(str);
        System.out.println(isPalindrome(str));
    }
}
