package Arrays;
public class A8{
    public static void maxcount(int arr[]) {
    int max = 0;
    int c = 0;
    // Find maximum value
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] > max) {
            max = arr[i];
        }
    }
    // Count occurrences of maximum
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == max) {
            c++;
        }
    }
    System.out.println("Count of maximum: " + c);
    int total = arr.length - c;
    System.out.println("Total count (other elements): " + total);
}


//leetcode Two Sum
public static  boolean twoSum(int[] arr, int target) {
 for(int i=0;i<arr.length-1;i++){
    for(int j=i+1;j<arr.length;j++){
        if(arr[i]+arr[j]==target){
            return true;
          //  return new int[]{i,j};
        }
    }
 }   
 return false;
}
    public static void main(String args[]){
        int arr[]={8,4,3,2,1,6};
        int target=16;
        System.out.println(twoSum(arr,target));
       // maxcount(arr);
    }
        
    }