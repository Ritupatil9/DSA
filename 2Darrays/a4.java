//searck key in sorted matrix.
//sorted row wise and coulmn wise.
//brute force method has 0(n^2 ) time complexity.
//binary search has O(nlog n) time complexity.
//staircase search approch is used here.
public class a4 {
    public static boolean  search(int matrix[][],int target){
        int n=matrix.length;
        int m=matrix[0].length;
        int row=0;
        int col=m-1;
        while (row<n && col>=0) {
            if(matrix[row][col]==target)
                return true;
            
            else if(matrix[row][col]>target)
                col--;
            
            else
                row++;
            
        }
            
        
        return false;
    }
   public static void main(String[] args) {
    int matrix[][]={  {10, 20, 30, 40},
    {15, 25, 35, 45},
    {27, 29, 37, 48},
    {32, 33, 39, 50}
    };
    System.out.println(search(matrix, 37));
    //search(matrix);
   } 
}
