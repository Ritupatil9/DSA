package Strings;
//lexigographically largest string
//use function compare to if it is 0 then the are qual 
//if it is +ve then  str1>str2 else str1<str2
public class s5 {
    public static void main(String[] args) {
       
        String fruits[]={"apple","mango","banana"};
        String largest=fruits[0];
        for(int i=1;i<fruits.length;i++) {
            if(largest.compareTo(fruits[i]) < 0){
                largest=fruits[i];
            }
       }System.out.println(largest);
}
}

//stringbuilder:mutable
