
import java.util.Arrays;
import java.util.Comparator;

//Fractional Knapsack Problem
//Weight and values of N items,put then in knapsack of capacity W to get max total val in knapsack
//Approach : Cal ratio of v/W and put in descending order

public class g2 {
    public static void main(String args[]){
    int val [] ={60,100,120} ; 
    int wgt [] ={10,20,30}   ;
    int w = 50;


    double ratio[][] =new double[val.length][2];
    //0=index 1=ratio
    for(int i=0;i<val.length;i++){
        ratio[i][0]=i;
        ratio[i][1]=val[i]/(double)wgt[i];

    }
       //sorted in ascending order
        Arrays.sort(ratio , Comparator.comparingDouble(o -> o[1]));
        int capacity =w;
        int finalVal =0;
        for(int i= ratio.length-1 ;i>=0;i--){
            int idx =(int)ratio[i][0];
            if(capacity >= wgt[idx]){
            finalVal += val[idx];
            capacity-=wgt[idx];
            }else{
                 finalVal +=(ratio[i][1]*capacity);
                 capacity =0;
                 break;
            }
        }

        System.out.println("Final value "+finalVal);
    }
}
