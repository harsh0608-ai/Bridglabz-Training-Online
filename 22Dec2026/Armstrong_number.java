public class Armstrong_number {
    public static void main(String[] args) {
        int[] numbers = {153, 240, 370};

        for (int num : numbers) {
            int temp = num;
            int sum = 0;
            int n=numbers.length;

            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, n);
                temp /= 10;
            }

            if (sum == num) {
                System.out.println(num + " -> Special Match");
            } else {
                System.out.println(num + " -> Regular");
            }
        }
    }
}