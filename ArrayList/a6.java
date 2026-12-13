package ArrayList;
import java.util.*;

class a6 {
    public static ArrayList<Integer> lonelyNumbers(ArrayList<Integer> nums) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.size(); i++) {
            int x = nums.get(i);
            int count = 0;

            for (int j = 0; j < nums.size(); j++) {
                if (nums.get(j) == x) {
                    count++;
                }
            }

            if (count == 1 && !nums.contains(x - 1) && !nums.contains(x + 1)) {
                result.add(x);
            }
        }
        return result;
    }
    
   //  public static int mostfrequent(ArrayList<Integr> list){
        
    // }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 6, 5, 8));
        System.out.println(lonelyNumbers(list));
    }
}
