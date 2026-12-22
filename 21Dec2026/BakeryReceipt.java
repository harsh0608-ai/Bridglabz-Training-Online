public class BakeryReceipt {
    public static void main(String[] args) {
        int loaves = 3;
        int buns = 4;

        double breadTotal = loaves * 40.0;
        double bunTotal = buns * 15.0;
        double bagFee = 5.0;
        double total = breadTotal + bunTotal + bagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n", loaves, breadTotal);
        System.out.printf("Butter Buns (%d x Rs 15.00) : Rs %.2f%n", buns, bunTotal);
        System.out.printf("Carry Bag Fee : Rs %.2f%n", bagFee);
        System.out.printf("Total Payable : Rs %.2f%n", total);
    }
}