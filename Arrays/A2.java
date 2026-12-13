/*linear search Time complexity O(n)

package Arrays;

public class A2 {
    public static int linearSearch(int marks[],int key){
for (int i=0;i<marks.length;i++){
    if(marks[i]==key){
        return i;
    }
}
return -1;
    }
    public static void main(String srgs[]){
int marks[]={12,34,5,62,1,53,5};
int key=11;
int index=linearSearch(marks, key);
if (index==-1){
    System.out.println("Not found");
}else{
System.out.println(index);
}
    }
}
*/

//largest number in Array 
package Arrays;

public class A2 {
   public static int largest(int marks[]){
    int large=Integer.MIN_VALUE;//-infinity
    for(int i=0;i<marks.length;i++){
    if (large<marks[i]){
    large=marks[i];
    }
}
    return large;
    }

    public static void main(String args[]){
int marks[]={12,34,5,2,1,53,5};
  int index=largest(marks)  ;
  System.out.println(index);
}     
}
/* 
package Arrays;
import java.util.*;


public class A3 {
    public static int smallest(int marks[]){
            int small=Integer.MAX_VALUE;
            for(int i=0;i<marks.length;i++){
                if(small>marks[i]){
                    small=marks[i];
                }
            }
              return small;
        }
    public static void main(String args[]){
        int marks[]={23,4,6,-4,5,2,1,55};
        int key=smallest(marks);
        System.out.println(key);
    }
}
    */