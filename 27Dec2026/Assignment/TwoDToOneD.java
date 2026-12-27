import java.util.Scanner;

public class TwoDToOneD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt();

        if (rows < 1 || columns < 1) {
            System.out.println("Invalid array size");
            return;
        }

        int[][] twoDimensionalArray = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("Enter value for row " + (i + 1) + ", column " + (j + 1) + ": ");
                twoDimensionalArray[i][j] = scanner.nextInt();
            }
        }

        int[] array = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = twoDimensionalArray[i][j];
                index++;
            }
        }

        System.out.print("One-dimensional array: ");
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
