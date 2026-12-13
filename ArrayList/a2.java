package ArrayList;
import java.util.*;

//container with the most water
public class a2 {
//brute fore
    public static int storewater(ArrayList<Integer> list){
      int maxwater =0;
     // int 
      for(int i=0;i<list.size();i++){
        for(int j=i+1;j<list.size();j++){
            int height=Math.min(list.get(i),list.get(j));
            int width=j-i;
            int currwater = height*width;
             maxwater = Math.max(currwater,maxwater);
        }
        
      }
      return maxwater;
    }
 // 2 pointer approach-O(N)
    public static int water(ArrayList<Integer> list){
        int maxwater=0;
        int lp=0;
        int rp=list.size()-1;
        while(lp<rp){
            //calxulate the water area
            int ht=Math.min(list.get(lp),list.get(rp));
            int width=rp-lp;
            int area=ht*width;
            maxwater=Math.max(maxwater,area);

            //update the pointers
            if(list.get(lp)<list.get(rp)){
             lp++;
            }else{
                rp--;
            }
        }
             return maxwater;
    } 
    public static void main(String args[]){
        ArrayList<Integer> list =new ArrayList<>();
        //1,8,6,2,5,4,8,3,7
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);
        
         System.out.println(storewater(list));
         System.out.println(water(list));
    }
}
