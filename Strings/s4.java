package Strings;
//substring:starts index is given and ends index excluded 
public class s4 {
    public static String substring(String str,int si,int ei){
        String substr="";
        for(int i=si;i<ei;i++){
            substr+=str.charAt(i);
        }
        return substr;
    }
    //time complexity:O(n)
    //Q3:convert to uppercase of first letter
    public static String uppercase(String str){
     //Character.toUpperCase(ch);
     StringBuilder sb =new StringBuilder("");
     char ch=Character.toUpperCase(str.charAt(0));
     sb.append(ch);

     for(int i=1;i<str.length();i++){
        if(str.charAt(i) == ' ' && i<str.length()-1){
            sb.append(str.charAt(i));
            i++;
            sb.append(Character.toUpperCase(str.charAt(i)));

        }else{
            sb.append(str.charAt(i));
        }
     }
     return sb.toString();
    }
    public static void main(String[] args) {
      String str="hi my name is ritu patil . "  ;
      //System.out.println(str.substring(0,5));
     // System.out.println(substring(str,0,5));
      System.out.println(uppercase(str));
    }
}
