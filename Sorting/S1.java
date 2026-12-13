package Sorting;
//Time complexity: O(n^2)
//Space complexity: O(1)
public class S1{
    public static void bubbleSort(int nums[]) {
        int n = nums.length;
        //how many turns 
        for (int i = 0; i < n - 1; i++) {
            //already last wale elements sorted hai so we do n-i-1
            //int count=0;
            for (int j = 0; j < n - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    // swapping
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                  //  count++;
                }
            }
        }   
    }
    public static void printArray(int nums[]) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        int nums[]={2,3,4,5,1};//best case
       // int n = nums.length;
       bubbleSort(nums);
       printArray(nums);
           
    }

}
 