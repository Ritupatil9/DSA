package Hashing;
//count  unique ele

import java.util.HashSet;

public class h5 {
    public static void main(String args[]){
      int num[]={1,2,5,7,3,1,6};
      //sets stores unique ele
    HashSet<Integer> hs =new HashSet<>();
    for(int i=0;i<num.length ;i++){
        hs.add(num[i]);
    }
    System.out.println(hs.size());
    }
}
