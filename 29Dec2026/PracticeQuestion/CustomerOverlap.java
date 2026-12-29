import java.util.ArrayList;

public class CustomerOverlap {
    public static void main(String[] args) {

        int[] cityMall = {11, 24, 37, 42};
        int[] airport = {18, 24, 42, 49};

        boolean[] lookup = new boolean[51];

        ArrayList<Integer> result = new ArrayList<>();

        for (int id : cityMall) {
            lookup[id] = true;
        }

        for (int id : airport) {
            if (lookup[id]) {
                result.add(id);
                lookup[id] = false;
            }
        }

        System.out.println("Dual-Branch Customers: " + result);
    }
}