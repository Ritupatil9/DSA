import java.util.*;

public class a1 {
    public static int search(int matrix[][],int key){
        int  n=matrix.length;
    int  m=matrix[0].length;
    int max=Integer.MIN_VALUE;
      for(int i=0;i<n;i++){
         for(int j=0;j<m;j++){
            if(max<matrix[i][j]){
             max=matrix[i][j];
      }
         }
        }
        return max;
    }
    //total cells = rows*column
    public static void main(String args[]){
    int matrix[][]=new int [3][3];
    Scanner sc=new Scanner(System.in);
    int  n=matrix.length;
    int  m=matrix[0].length;
    //input
   for(int i=0;i<n;i++){
    for(int j=0;j<m;j++){
        matrix[i][j]=sc.nextInt();
    }
   }
   //print output
   System.out.println(search(matrix, 4));
    }
}
