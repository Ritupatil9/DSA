package Queue; 
//MAXIMUM OF ALL SUBARRAYS OF SIZE K USINg Deque

public class Q15 {
    public static void main(String[] args) {
        int arr[]={1,3,-1,-3,5,3};
        System.out.println(arr.length);
         int k=3;
         for(int i=0;i<=arr.length-k;i++){
            int max=Integer.MIN_VALUE;//- infinity
            for(int j=i;j<i+k;j++){
                max=Math.max(max, arr[j]);
            }
            System.out.print(max+" ");
         }
    }
}
