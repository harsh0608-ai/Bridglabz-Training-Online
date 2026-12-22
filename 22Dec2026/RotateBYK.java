import java.util.Arrays;

public class RotateBYK {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int n = arr.length;

        k = k % n;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = arr[(i + k) % n];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(result));
    }
}