
//Rotate the array:rotate k times from last to first
package Arrays;
public class A7{
    public static void reverse(int arr[],int start,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

    public class checksorted {

    public static boolean check(int[] nums) {
    int count = 0;

    for (int i = 0; i < nums.length; i++) {
        if (nums[i] > nums[(i + 1) % nums.length]) {
            count++;
        }
        if (count > 1) return false;
    }
    return true;
}
    }
public static void main(String args[]){
    int arr[]={3,-2,1,4,6,9,8};
    // k=k%arr.length   
    int k=14;//rotations== % arr.length 
    k=k%arr.length;
    //reverse the whole array
    reverse(arr,0,arr.length-1);
    //reverse first k elements
    reverse(arr, 0, k-1);
    //reverse the element after the kth index
    reverse(arr, k, arr.length-1);
    for(int i = 0; i < arr.length; i++){
      System.out.print(arr[i] + " ");
    }
    }
}





