public class tut5 {
    public static void main(String[] args) {

        int[] seals = {1, 2, 4, 5, 6};

        int n = seals.length + 1;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int num : seals) {
            actualSum += num;
        }

        int missing = expectedSum - actualSum;

        System.out.println("Missing Seal Number: " + missing);
    }
}