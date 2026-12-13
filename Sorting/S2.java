package Sorting;
//selection sort
//smallest element ko select karna and usse first index pe swap karna
//time complexity: O(n^2)
public class S2 {
   public static int[] selectionSort(int nums[]){
      int n=nums.length;
      for(int i=0;i<n-1;i++){
         int minindex=i;
         for(int j=i+1;j<n;j++){
            if(nums[j]<nums[minindex]){
               minindex=j;
            }
            
         }

         //swapping
         int temp =nums[minindex];
         nums[minindex]=nums[i]; 
         nums[i]=temp;
      }
      return nums;
   }
     public static void main(String[] args) {
        int nums[]= {5,4,3,2,1};
         int sorted[]=selectionSort(nums);
         for(int i=0;i<sorted.length;i++){
            System.out.print(sorted[i]+" ");
         }

     }
}
