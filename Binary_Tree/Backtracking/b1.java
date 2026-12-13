public class b1 {

    public static void findsubset(String str,String ans,int i){
        if(i==str.length()){
            System.out.println(ans);
            return;
        }

        //yes choice:include the character
        findsubset(str, ans+str.charAt(i), i+1);
        //no choice:exclude the character
        findsubset(str, ans, i+1);
    }
    public static void main(String[] args) {
        String str="abc";
        findsubset(str, " ", 0);
    }
}
