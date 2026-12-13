package Bit_Manipulation;

public class B3 {
    //get ith bit
    public static int getIthBit(int n,int i){
        int bitmask=1<<i;
        if((n & bitmask)==0){
            return 0;
        }else{
            return 1;
        }
    }
    //set i th bit:set to 1
    public static int setIthBit(int n,int i) {
        int bitmask =1<<i;
        return n|bitmask;
    }
    //clear i th bit
    public static int clearIthBit(int n,int i){
        int bitmask=~(1<<i);
        return n&bitmask;

    }
    //clear last i bits
  
    
    //update i th bit
    public static int updatebit(int i,int n,int newbit){
        if(newbit==0){
            return clearIthBit(n, i);
        }else{
            return setIthBit(n, i);
        }
    }
    public static void main(String args[]){
        
   System.out.println(updatebit(2,10,1));
    }
    
}
