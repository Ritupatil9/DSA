public class r4{
    //PROBLEM: friends party pairs
    public static int pair(int n){
        //base case
        if(n==1 || n==2){
            return n;
        }
        //choice
        int fnm1 = pair(n-1);//single
        //pair
        int fnm2 =pair(n-2);
        int ways = (n-1)*fnm2;//pair

         int totalways =fnm1 + ways;
         return totalways;  
    }
    public static void main (String args[]){
       int n=5;
         System.out.println(pair(n));
    }
}