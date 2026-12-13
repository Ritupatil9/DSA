package Bit_Manipulation;

public class B0 {

    // decimal to binary
    public static String convert(String n) {
        StringBuffer sb = new StringBuffer();

        while (n > 0) {
            if (n % 2 == 1) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            n = n / 2;
        }

        sb.reverse();
        return sb.toString();
    }
    //binary to decimal
    public static String convertb(int n){
     int len=n.length;

    }
    public static void main(String[] args) {
        System.out.println(convert(10)); // 1010
    }
}
