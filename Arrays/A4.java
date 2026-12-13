/*Reverse an ARRAY
//swapping the values is best way to reverse an array
package Arrays;
import java.util.*;
public class A4{
    public static void reverse(int marks[]){
  int first=0, last=marks.length-1;
  while(first<last){
    int temp=marks[last];
    marks[last]=marks[first];
    marks[first]=temp;

    first ++;
    last --;

  }
    }
        public static void main(String args[]){
        int marks[]={1,2,5,3,6,7,33};
        reverse(marks);
        for (int i=0;i<marks.length;i++){
          System.out.println(marks[i]+ " ");
        }
           System.out.println();
    }
}
*///reverse an array from a given range
public class A4 {
  public static void reverse(int nums[], int start, int end){
    while(start < end){
      int temp = nums[start];
      nums[start] = nums[end];
      nums[end] = temp;
      start++;
      end--;
    }
  }
  public static void main(String args[]){
    int nums[] = {-3, 4, 2, 8, 3, 9, 6, 2, 8, 10};
    reverse(nums, 3, 7);
    for(int i = 0; i < nums.length; i++){
      System.out.print(nums[i] + " ");
    }
  }
}