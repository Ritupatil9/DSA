/* CREATION  OF ARRAY

    datatype arrayName[]=new datatype[size];
    int marks[] =new int[5];
    int numbers[]={1,2,3};
*/
package Arrays;
import java.util.*;
/*
public class A1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[6]; // only need size 6

        System.out.println("Enter 6 marks:");

        for(int i = 0; i < marks.length; i++){
            marks[i] = sc.nextInt();
        }

        System.out.println("You entered:");
        for(int i = 0; i < marks.length; i++){
            System.out.print(marks[i] +" ");
        }

        sc.close();
    }
}
*/
//leetcode easy : duplicate in array 
public class A1{

       static int findMinDiff(int[] nums) {
       //    m = arr.length;
       // int m 
        // Sort the given packets
         Arrays.sort(nums);

        int minDiff = Integer.MAX_VALUE;

        for (int i = 1; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];
            if (diff < minDiff) {
                minDiff = diff;
                System.out.println("Minimum difference is between " + nums[i] + " and " + nums[i - 1]);
            }

        }
        return minDiff;
    }
    public static void majorityele(int nums[]){

        for (int i=0;i<nums.length;i++ ){
            int count=1;
            for(int j=1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count ++;
                }
            }
            if(count>nums.length/2){
                System.out.println("Majority element is: " + nums[i]);
                return;
            }
        }
        System.out.println("No Majority element found");

    }
    public static void main(String args[]){
    int nums[]={10,10,3,7,4};
    //System.out.println(findMinDiff(nums));
    majorityele(nums);
        }

}