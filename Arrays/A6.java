/* TIME COMPLEXITY =  O(n)
=========Trapping rainwater(MEDIUM LEVEL DSA QUE)=============== */
package Arrays;
public class A6{
    public static int trappedwater(int height[]){
    //calculate the left max -array
    int n=height.length;
    int leftmax[]=new int[n] ;
    leftmax[0]=height[0];
    for(int i=1;i<n;i++){
        leftmax[i]=Math.max(height[i],leftmax[i-1]) ;   }

    //calculate the right max -array
    int rightmax[]=new int[n] ;
    rightmax[n-1]=height[n-1];
    for(int i=n-2;i>=0;i--){
        rightmax[i]=Math.max(height[i],rightmax[i+1]) ;   }
    //calculate the minimum of those =waterlevel
    int trapwater=0;
    for(int i=0;i<n;i++){
        int waterlevel = Math.min(leftmax[i],rightmax[i]);
        //trapped water =min(left ,right)-height[i]
        trapwater +=waterlevel-height[i];
    }
    return trapwater;

    }
    public static void main(String args[]){
    int height[]={4,2,0,3,2,5};
     System.out.println("Total trapped water is : "+trappedwater(height)+" liters");
    }
}