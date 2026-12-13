//Diagonal sum
//we have 2 diagonals :primary and secondary
//primary diagonal has i==j indexes
//secondary diagonal
public class a3 {
    public static int psum(int matrix[][]){
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(i==j){
                    sum+=matrix[i][j];
                }
              else if(i+j==matrix.length-1){
              sum+=matrix[i][j];
              }
            }
        }
        return sum;
    }
    //this is more optimize method with time complexity 0(n)
    public static int dsum(int matrix[][]){
        int sum=0;
        for(int i=0;i<matrix.length;i++){
         sum+=matrix[i][i];
         if(i!=matrix.length-1-i){
            sum+=matrix[i][matrix.length-i-1];
         }
        }
    return sum;

    }

    public static void main(String[] args) {
       int matrix[][] = {
            {1, 2, 3},
            {5, 6, 7},
            {9, 10, 11},
            
        };  
        System.out.println(psum(matrix));
               System.out.println(dsum(matrix));


    }
}
