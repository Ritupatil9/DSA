package Heaps;
//Heap Sort

//1. Build Max Heap
//2. Root ko last se swap karo
//3. Heap size 1 kam karo
//4. Heapify karo
//5. Repeat
public class h2 {
    public static void heapify(int arr[],int size,int i){
        int left =2*i+1;
        int right=2*i+2;
        //Left max index is parent
        int max= i;
        if(left <size && arr[left]>arr[max]){
            max=left;
        }
        if(right <size && arr[right]>arr[max]){
            max=right;
        }
        if(max!=i){
            //swap
            int temp=arr[i];
            arr[i]=arr[max];
            arr[max]=temp;
            heapify(arr, size, max);
        }
    }
    public static void heapsort(int arr[]){
        int n=arr.length;
        //build max heap
        for(int i=n/2;i>=0;i--){
            heapify(arr, n, i);
        }

        //dealete element from heap and put it at end of array
        for(int i=n-1;i>0;i--){
            //swap first and last element
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            heapify(arr, i, 0);
        }
    }


    public static void main(String[] args) {
        int arr[]={3,2,5,1,4};
        heapsort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
