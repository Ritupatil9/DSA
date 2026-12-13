public class r7 {
    
     public static int index(int arr[],int target,int si,int ei){
        int mid =si+(ei-si)/2;

          //Base case
          if(si>ei){
            return -1;
          }
         
          if(arr[mid]==target){
            return mid;

          }
          //mid on L1 
          if(arr[si]<=arr[mid]  ){
             //case a :search on left side
             if(arr[si]<=target && target<=arr[mid]){
                return index(arr, target, si,mid-1);
             }else{
             //case b:search on the right
             return index(arr, target, mid+1, ei);
             }
          }

       //mid on L2
          else{
          //case c:right of the L2
          if(arr[mid]<=target && target >=arr[ei]){
            return index(arr, target, mid+1, ei);
          }else{

            //case d:on left side
            return index(arr, target, si, mid-1);
          }
          }
     }
    public static void main(String ars[]){
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
        int pidx=index(arr, target, 0, arr.length-1);
        System.out.println(pidx);
    }

}
