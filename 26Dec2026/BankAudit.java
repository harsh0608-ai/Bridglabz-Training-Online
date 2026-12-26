public class BankAudit {
    public static void main(String[] args) {

        int[] deposits = {500, 0, 1200, 99999, 300};
        int total = 0;

        for (int deposit : deposits) {

            if (deposit == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (deposit == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            total += deposit;
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}