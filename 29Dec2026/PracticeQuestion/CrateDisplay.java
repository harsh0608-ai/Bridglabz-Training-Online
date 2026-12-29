public class CrateDisplay {

    static int countCrates(int tiers) {

        // Base case
        if (tiers == 0) {
            return 0;
        }

        // Recursive case
        return tiers + countCrates(tiers - 1);
    }

    public static void main(String[] args) {

        String fruit = "Apples";
        int tiers = 6;
        double costPerCrate = 0;

        if (fruit.equalsIgnoreCase("Apples")) {
            costPerCrate = 250.00;
        } else if (fruit.equalsIgnoreCase("Oranges")) {
            costPerCrate = 180.00;
        }

        int totalCrates = countCrates(tiers);
        double totalValue = totalCrates * costPerCrate;

        System.out.println(String.format(
                "Display: %s (%d Tiers) -> Total Crates: %d | Total Value: Rs %.2f",
                fruit, tiers, totalCrates, totalValue));
    }
}