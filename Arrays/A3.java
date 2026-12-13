// Binary Search  : Is used for sorted array like dictonary 
//It may be inn ascending order or i descending order
//use concept of mid terms -----TIME COMPLEXITY =O( log n )
public class A3{
    public static int binarySearch(int marks[],int key){
        int start=0;
        int  end=marks.length-1;
        while(start<=end){
            int mid=(start+end)/2;

        //1
        if(marks[mid]==key){
            return mid;
        }
        //2 right condition
        if(marks[mid]< key){
            start=mid+1;
        }else{//left
            end=mid-1;
        }
        }
        return -1;
    }
    public static void main(String[] args) {
        int marks[]={1,2,4,6,3,9,8};  
        int key=8;
        int index=binarySearch(marks, key);
        System.out.println(index);
    }
}