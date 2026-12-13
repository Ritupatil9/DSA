package ArrayList;
import java.util.*;

class a5 {
    public static boolean isMonotonic(ArrayList<Integer> list) {
        boolean inc = true;
        boolean dec = true;

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) < list.get(i - 1)) inc = false;
            if (list.get(i) > list.get(i - 1)) dec = false;
        }

        return inc || dec;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 7, 2, 3));
        System.out.println(isMonotonic(list)); // true
    }
}
