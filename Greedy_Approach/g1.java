import java.util.*;

public class g1{
    public static void main(String[] args){
       //Local optimize choice at each stage and hopr to achieve global optimum .
       //optimization,sorting ,no fixed rule 
       
       //Activity selection problem :0(n) 
       //Same logic for disjoint set and maximum meeting in a room problem
       //PROBLEM  : N Activities with start and finish time . Select the maximum number of activities that can be performed by a single person  , 
       // assuming that a person can only work on a single activity at a time .
        
        //Activiies are sorted according to their finish time
        
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};
        // sorting
        int activities[][] = new int[start.length][3] ;
        
        //0=index 1=start 2=end
        for(int i=0;i<start.length ;i++){
            activities[i][0] =i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];

        }

        //lambda functions :sort according to end time
        Arrays.sort(activities , Comparator.comparingDouble(o -> o[2]));
        int maxact =0;
        
        ArrayList<Integer> ans =new ArrayList<>();
         maxact =1;
         ans.add(activities[0][0]);
        int lastend =activities[0][2];
        for(int i=0;i<end.length ;i++){
            if(activities[i][2]>=lastend){
                //activity select
                maxact++;
                ans.add(activities[i][0]);
                lastend = activities[i][2];
            }
        }

        System.out.println("max activities perfromed "+maxact);
        for(int i =0; i <ans.size() ; i++){
            System.out.println("A"+ans.get(i) +" ");
        }


    }
}