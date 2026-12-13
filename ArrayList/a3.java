package ArrayList;
import java.util.*;
public class a3 {
//brute force method
    public static boolean pairsum1(ArrayList<Integer> list,int target){
        for(int i=0;i<list.size();i++){
            for(int j=i+1;j<list.size();j++){
                if(list.get(i)+list.get(j)==target){
                    return true;
                }
            }
        }
        return false;
    }

   //optimize method
   // 2 pointer approach
    public static int pairsum2(ArrayList<Integer> list,int target){
        int lp=0;
        int rp=list.size()-1;
        int count=0;
        while(lp != rp){
             //case1
             if(list.get(lp)+list.get(rp) == target){
               count++;
               lp++;
               rp--;
             }

             if(list.get(lp)+list.get(rp)<target){
                      lp++;
             }else{
                rp--;
             }
        }
        return count;
    }
    public static void main(String args[]){

    ArrayList<Integer> list =new ArrayList<>();
    list.add(1);
    list.add(2);
     list.add(3);
    list.add(4);
     list.add(5);
    list.add(6);
    System.out.println(pairsum1(list, 12));
    System.out.println(pairsum2(list, 8));

    }
}
