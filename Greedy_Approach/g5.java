//Indian coin=canonical coin system
//Find min no of coin/notes to make change for a value V
//Approach : loop in array if coin[i]<amount
//while coin[i]< amount =count++ &amount -coin[i] 

import java.util.*;

public class g5 {
    public static void main(String[] args) {
        int coins[]={2000,500,100,50,20,10,5,2,1};

        int count =0;
        int amount =590;
        ArrayList<Integer> ans =new ArrayList<>();

        for(int i=0;i<coins.length;i++){
            if(coins[i]<=amount){
                while(coins[i]<=amount){
                    count++;
                    ans.add(coins[i]);
                    amount=amount-coins[i];
                }
            }
        }
        System.out.println(count);
        for(int i = 0;i<ans.size();i++){
           System.out.print(ans.get(i)+" ");
    }
    }
}
