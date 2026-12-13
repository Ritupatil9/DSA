public class r1 {
    //n natrural numbers
    public static void printdec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
            System.out.print(n+" ");
            printdec(n-1);
    }
    //factorial
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        int fn=n*fact(n-1);
        return fn;
    }

    //sum of first n natural number
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        int sn=n+sum(n-1);
        return sn;
    }

    //fabonacci series
    public static int fabonacci(int n){
         if(n==0 || n==1){
        return n;
         }
         int fibnm1=fabonacci(n-1);
         int fibnm2=fabonacci(n-2);
         int fibn =fibnm1+fibnm2;
         return fibn;
    }
    //check if array is sorted or not
    public static boolean isSorted(int[] arr,int i) {
       if(i==arr.length-1){
        return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    //first occurence of an element in array

    public static int firstoccurence(int arr[],int key,int i ){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return firstoccurence(arr, key, i+1);
    } 

    public static int lastoccurence(int arr[],int key,int i ){
        if(i==arr.length){
            return -1;
        }
        int isFound=lastoccurence(arr, key, i+1);
        if(isFound == -1 && arr[i]==key){
            return i;
        }

        return isFound;
    } 

    public static int power(int x ,int n){
        if(n==0){
            return 1;
        }
      int xpn1=power(x,n-1);
       int xpm = x *xpn1;
        return xpm;
    }

    //optimized method
    public static int power1(int x,int n){
        if(n==0){
            return 1;
        }
        int powerO= power1(x,n/2);
        int powerOSq= powerO*powerO;
        //n is odd
        if(n%2!=0){
         powerOSq=x*powerOSq;
        }return powerOSq;
    }
    public static void main(String[] args){
            int arr[]={1,5,6,5,5};
            int n=6;
            printdec(n); 
           // System.out.println(fact(n));
            //System.out.println(sum(n));
           // System.out.println(fabonacci(n));
           // System.out.println(isSorted(arr,0));
           // System.out.println(firstoccurence(arr, n, 0));
            System.out.println(lastoccurence(arr, 5, 0));
            System.out.println(power1(2,10));
    }
}
