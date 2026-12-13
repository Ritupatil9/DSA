package Bit_Manipulation;
//Bitwise operators
//and=& , or=| ,XOR= ^, 1's comp = ~

public class B1 {
    public static void main(String[] args) {
        //binary and
        System.out.println(5& 6);
        //bianry and
        System.out.println(5 | 6); 
        // bitwise XOR operation
        System.out.println(5^6);
        //1's complement
        System.out.println((~ 0));
        //binary left shift: << (a*2^b)
        System.out.println(4<<2);
        //binary right shift : >>(a/2^b)
        System.out.println(6>>1);


    }
}
