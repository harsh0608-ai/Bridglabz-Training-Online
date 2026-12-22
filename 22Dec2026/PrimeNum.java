import java.util.ArrayList;

public class PrimeNum {
    public static void main(String[] args) {
        ArrayList<Integer> primes = new ArrayList<>();

        for (int num = 10; num <= 30; num++) {
            boolean isPrime = true;

            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primes.add(num);
            }
        }

        System.out.println("count of Prime number : "+ primes.size());
    }
}