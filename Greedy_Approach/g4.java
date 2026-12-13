
import java.util.*;


//MAX LENGTH CHAIN OF PAIRS
//sort based on second no
//select 1st pair  the in loop check b<c and update lastselected
//same code as activity selection :g1   
//0(nlogn)

 public class g4{
    public static void main(String[] args) {
        int pairs[][] ={{5,24},{39,60},{5,28},{27,40},{50,90}};
        Arrays.sort(pairs,Comparator.comparingDouble(o -> o[1]));

        int chainlen=1;
        int chainend =pairs[0][1];
        for(int i=0;i<pairs.length;i++){
            if(pairs[i][0] >chainend){
                chainlen++;
                chainend =pairs[i][1];
            }
        }
        System.out.println(chainlen);
    }
}