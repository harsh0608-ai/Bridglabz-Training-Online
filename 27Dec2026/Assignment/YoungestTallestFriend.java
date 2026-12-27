import java.util.Scanner;

public class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age and height of " + names[i] + ": ");
            ages[i] = scanner.nextInt();
            heights[i] = scanner.nextDouble();
        }

        int youngest = 0;
        int tallest = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }

        System.out.println("Youngest friend: " + names[youngest] + ", age " + ages[youngest]);
        System.out.println("Tallest friend: " + names[tallest] + ", height " + heights[tallest]);
    }
}
