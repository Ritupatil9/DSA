//tiling problem 
public class r2 {

    public static int tiling(int n){

        //base case
        if(n==0 || n==1){
            return 1;
        }
        
        //vertical chioce
        int fnm1 =tiling(n-1);

        //horizontal choices
        int fnm2=tiling(n-2);
        int total =fnm1 + fnm2;
           return total;

    }
    public static void main(String args[]){
//In given 2*n board how many 2*1 tiles can be arranged
 System.out.print(tiling(4));
   
    }
}
