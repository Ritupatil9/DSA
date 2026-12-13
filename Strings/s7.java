package Strings;
//toggle character case
public class s7 {
    public static String toggle(String s){
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<s.length();i++){
         char ch=s.charAt(i);
         if(Character.isUpperCase(ch)){
            sb.append(Character.toLowerCase(ch));
         }else{
            sb.append(Character.toUpperCase(ch));
         }
}    
        return sb.toString();
    }
    //reverse the string

    public static String reverse(String s){
        StringBuilder sb =new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
    public static int myAtoi(String s) {
        int i = 0, n = s.length();
        int sign = 1;
        long result = 0;

        // 1. Skip leading whitespaces
        s=s.trim();
        

        // 2. Check sign
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // 3. Convert digits
        while (i < n && Character.isDigit(s.charAt(i))) {
            result = result * 10 + (s.charAt(i) - '0');

            // 4. Handle overflow
            if (sign == 1 && result > Integer.MAX_VALUE)
                return Integer.MAX_VALUE;
            if (sign == -1 && -result < Integer.MIN_VALUE)
                return Integer.MIN_VALUE;

            i++;
        }

        return (int)(sign * result);
    }
    public static void main(String[] args) {
        String s="91283472332";        ;
        //System.out.println(toggle(s));
        String s1="   Hello World   ";
        int res=myAtoi(s);
        System.out.println(res);
       // System.out.println(s.trim());
        //String str="abcdefghti";
        
        //System.out.println(reverse(str));
    }
}
