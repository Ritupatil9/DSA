//DAY 5
//codechef 
public class A10 {
    //find the maximum sum of two distinct integer of an array
    public static void twomax(int arr[]){
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max1){
                max2=max1;
                max1=arr[i];
            }
            else if(arr[i]>max2 && arr[i]!=max1){
                max2=arr[i];
            }
        }
        System.out.println("Maximum sum of two distinct integers: " + (max1 + max2));
    }
    public static void smalllarge(int arr[]){
      int small=Integer.MAX_VALUE;
      int large=Integer.MIN_VALUE;
      for(int i=0;i<arr.length;i++){
        if(arr[i]>large){
            large=arr[i];

        }if(arr[i]<small){
            small=arr[i];
        }
      }
        System.out.println("Smallest element: " + small);
        System.out.println("Largest element: " + large);
    }
    public static void main(String args[]){
        int arr[]={5,3,1,4,2};
        twomax(arr);
        smalllarge(arr);
    

    }
    

}
