import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {0,0,0,1,2};
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }

        while (j < arr.length) {
            arr[j] = 0;
            j++;
        }

        System.out.println("Compacted Row: " + Arrays.toString(arr));
    }
}