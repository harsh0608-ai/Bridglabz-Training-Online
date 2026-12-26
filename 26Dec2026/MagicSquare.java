public class MagicSquare {
    public static void main(String[] args) {

        int[][] grid = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        int n = grid.length;
        int target = 0;
        boolean isMagic = true;

        for (int j = 0; j < n; j++) {
            target += grid[0][j];
        }
        for (int i = 0; i < n; i++) {
            int rowSum = 0;
            int colSum = 0;

            for (int j = 0; j < n; j++) {
                rowSum += grid[i][j];
                colSum += grid[j][i];
            }

            if (rowSum != target || colSum != target) {
                isMagic = false;
                break;
            }
        }

        if (isMagic) {
            int diagonal1 = 0;
            int diagonal2 = 0;

            for (int i = 0; i < n; i++) {
                diagonal1 += grid[i][i];
                diagonal2 += grid[i][n - i - 1];
            }

            if (diagonal1 != target || diagonal2 != target) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }
    }
}