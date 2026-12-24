public class PascalTriangal {
    public static void main(String[] args) {
        int n = 5;
        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            String row = "";

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    arr[i][j] = 1;
                } else {
                    arr[i][j] = arr[i - 1][j - 1]
                            + arr[i - 1][j];
                }

                row += arr[i][j] + " ";
            }

            System.out.println(row.trim());
        }
    }
}