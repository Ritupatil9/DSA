//2D arrays;excel sheet 

public class A9 {
    public static void minmax(int nums[]){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
            if(nums[i]<min){
                min=nums[i];
            }
        }
        System.out.println("maximum is "+max);
        System.out.println("minimum is "+min);
    }
    public static void reverse(int nums[],int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start] =nums[end];
            nums[end]=temp;       
            start++;
            end--;
        }
}

 public static void main(String args[]){
  int nums[]={3,5,4,1,9};
  minmax(nums);
  reverse(nums, 0, nums.length - 1);
    for(int i = 0; i < nums.length; i++){
        System.out.print(nums[i] + " ");
        }
  }
 
}
