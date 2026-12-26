public class StarPattern {
    public static void main(String[] args) {

        int n = 4;

        for (int i = 1; i <= n; i++) {
            String row = "";

            for (int j = 1; j <= n - i; j++) {
                row += " ";
            }

            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    row += "*";
                } else {
                    row += " ";
                }
            }

            System.out.println(row);
        }

        for (int i = n - 1; i >= 1; i--) {
            String row = "";

            for (int j = 1; j <= n - i; j++) {
                row += " ";
            }

            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    row += "*";
                } else {
                    row += " ";
                }
            }

            System.out.println(row);
        }
    }
}