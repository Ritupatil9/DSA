package Bit_Manipulation;
//no is odd or even
public class B2 {
    public static void oddeven(int n){
       // int bitmask=1;
        if((n & 1)== 0){
            System.out.println("even no");
        }else{
            System.out.println("odd no");
        }
    }
    public static void main(String args[]){
        //odd lsb=1 ;even lsb=0
        oddeven(6  );
    }
}
