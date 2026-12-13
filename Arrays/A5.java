/* 
//pairs in an array TIME COMPLEXITY :O(n^2)
package Arrays;
public class A5 {
    public static void pairs(int nums[]){
        for(int i=0;i<nums.length;i++){
            int curr=nums[i];
            for(int j=i+1;j<nums.length;j++){
              System.out.print("("+curr+","+nums[j]+")");
            }
            System.out.println();
        }
    }
   public static void main(String rags[]){
    int nums[]={2,3,4,5,7,8};
    pairs(nums);
   }
}
*/

//print subarrays: A continuous part of array
//nested loops :TOTAL SUBARRAYS=n(n+1)/2
//sum of element of arrays using brute force method but time complexity is O(n^3)  so there is an alternative prefix sum
package Arrays;
public class A5{

    //kadanes algorithm:TIME COMPLEXITY :O(n)
    public static void kadanes(int nums[]){
        int maxsum=Integer.MIN_VALUE;
        int cursum=0;
        for (int i=0;i<nums.length;i++){
            cursum=cursum+nums[i];
            if(cursum<0){
                cursum=0;
            }
            maxsum=Math.max(cursum,maxsum);
        }
        System.out.println(maxsum);
    }
public static void prefixsum(int nums[]){//TIME COMPLEXITY :O(n^2)
      int cursum=0;
      int maxsum=Integer.MIN_VALUE;
      int prefix[]=new int[nums.length];
      //calculate prefix array
      prefix[0]=nums[0];
      for(int i=1;i<prefix.length;i++){
       prefix[i]=prefix[i-1]+nums[i];
      }
    for(int i=0;i<nums.length;i++){
        for(int j=i;j<nums.length;j++){
       cursum =i== 0 ? prefix[j]:prefix[j]-prefix[i-1];
        
       if(maxsum<cursum){
        maxsum=cursum;
       }
    
        }
      }
      System.out.println("maximum sum is "+maxsum);

}
   public static void subarray(int nums[]){
    for(int i=0;i<nums.length;i++){
        for (int j=i;j<nums.length;j++){
            for(int k=i;k<=j;k++){
                System.out.print(nums[k]+" ");
            }
            System.out.println();
        }
    }
   }
   //leetcode max subarray sum :Passes all test cases
   public static int maxSubArray(int[] nums) {

        int maxSoFar = nums[0];        // stores overall maximum sum
        int maxEndingHere = nums[0];   // stores current subarray sum

        for (int i = 1; i < nums.length; ++i) {

            // Either extend the old subarray or start new from nums[i]
            maxEndingHere = Math.max(maxEndingHere + nums[i], nums[i]);

            // Update the overall maximum
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }

    public static void sum(int nums[]){//brute force method
        int cursum=0;
        int maxsum=Integer.MIN_VALUE;
    for(int i=0;i<nums.length;i++){
        int start=i;
        for(int j=i;j<nums.length;j++){
        int end=j;
        cursum=0;
        for (int k=start;k<=end;k++){//print sum
            //System.out.print(nums[k]+" ");
          cursum +=nums[k];
        }System.out.println("curr sum is "+cursum);
       if(maxsum<cursum){
        maxsum=cursum;
       }
    
        }
      }
      System.out.println("maximum sum is "+maxsum);
    }
public static void main(String[] args) {
    int nums[]={-2,4,-1,-3,2,5};
    // subarray(nums);
    //  sum(nums);
    // prefixsum(nums);
     // sum(nums);
     
     System.out.println(maxSubArray(nums));
}
}